package com.university.employment.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.entity.Resume;
import com.university.employment.mapper.ResumeMapper;
import com.university.employment.service.ResumeService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFont;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * 简历服务实现类
 */
@Service
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, Resume> implements ResumeService {

    @Override
    @Transactional
    public void createResume(Resume resume) {
        if (resume.getStudentId() == null) {
            throw new RuntimeException("学生ID不能为空");
        }

        // 如果标记为默认简历，则先清除其他默认
        Integer isDefault = resume.getIsDefault();
        if (Objects.equals(isDefault, 1)) {
            clearDefaultFlag(resume.getStudentId());
        } else {
            // 如果学生还没有简历，则自动设为默认
            long count = lambdaQuery()
                    .eq(Resume::getStudentId, resume.getStudentId())
                    .count();
            resume.setIsDefault(count == 0 ? 1 : 0);
        }

        resume.setCompleteness(calculateCompleteness(resume));
        save(resume);
    }

    @Override
    @Transactional
    public void updateResume(Resume resume) {
        if (resume.getId() == null || resume.getStudentId() == null) {
            throw new RuntimeException("参数错误");
        }

        Resume existing = getOwnedResume(resume.getId(), resume.getStudentId());

        resume.setCompleteness(calculateCompleteness(resume));

        if (Objects.equals(resume.getIsDefault(), 1)) {
            clearDefaultFlag(resume.getStudentId());
            resume.setIsDefault(1);
        } else if (resume.getIsDefault() == null) {
            // 未显式指定默认状态时保留原值
            resume.setIsDefault(existing.getIsDefault());
        }

        updateById(resume);
    }

    @Override
    public List<Resume> getStudentResumes(Long studentId) {
        LambdaQueryWrapper<Resume> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Resume::getStudentId, studentId)
               .orderByDesc(Resume::getIsDefault)
               .orderByDesc(Resume::getCreateTime);

        return list(wrapper);
    }

    @Override
    @Transactional
    public void setDefaultResume(Long resumeId, Long studentId) {
        getOwnedResume(resumeId, studentId);

        clearDefaultFlag(studentId);

        Resume resume = new Resume();
        resume.setId(resumeId);
        resume.setIsDefault(1);
        updateById(resume);
    }

    @Override
    public Integer calculateCompleteness(Resume resume) {
        int completeness = 0;
        
        // 基本信息 20%
        if (StrUtil.isNotBlank(resume.getBasicInfo())) {
            completeness += 20;
        }
        
        // 教育经历 25%
        if (StrUtil.isNotBlank(resume.getEducationInfo())) {
            completeness += 25;
        }
        
        // 项目经历 25%
        if (StrUtil.isNotBlank(resume.getProjectInfo())) {
            completeness += 25;
        }
        
        // 技能信息 15%
        if (StrUtil.isNotBlank(resume.getSkillInfo())) {
            completeness += 15;
        }
        
        // 获奖信息 15%
        if (StrUtil.isNotBlank(resume.getAwardInfo())) {
            completeness += 15;
        }
        
        return Math.min(completeness, 100);
    }

    @Override
    public byte[] exportResumePdf(Long resumeId) {
        Resume resume = getById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            PDFont contentFont = resolveContentFont(document);
            PDFont headingFont = contentFont;

            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float usableWidth = page.getMediaBox().getWidth() - 100;

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(headingFont, 18);
                contentStream.setLeading(22f);
                contentStream.newLineAtOffset(50, page.getMediaBox().getHeight() - 60);
                contentStream.showText(StrUtil.isNotBlank(resume.getTitle()) ? resume.getTitle() : "个人简历");
                contentStream.newLine();

                contentStream.setLeading(18f);

                writeSection(contentStream, headingFont, contentFont, "基本信息", resume.getBasicInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "教育经历", resume.getEducationInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "项目经历", resume.getProjectInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "技能信息", resume.getSkillInfo(), usableWidth);
                writeSection(contentStream, headingFont, contentFont, "获奖信息", resume.getAwardInfo(), usableWidth);

                contentStream.endText();
            }

            document.save(outputStream);
            return outputStream.toByteArray();
        } catch (IOException ex) {
            throw new RuntimeException("导出简历失败", ex);
        }
    }

    // /**
    //  * 解析内容字体，优先加载支持中文的系统字体，否则退回标准字体
    //  */
    private PDFont resolveContentFont(PDDocument document) throws IOException {
        // 常见的中文字体候选（Windows / macOS / Linux）
        List<String> candidates = Arrays.asList(
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\msyh.ttc",      // 微软雅黑
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simhei.ttf",     // 黑体
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simsun.ttc",     // 宋体
                System.getenv("WINDIR") == null ? null : System.getenv("WINDIR") + "\\Fonts\\simfang.ttf",    // 仿宋
                "/System/Library/Fonts/STHeiti Light.ttc",                                                      // macOS 黑体
                "/System/Library/Fonts/PingFang.ttc",                                                           // macOS 苹方
                "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttc",                                       // Linux Noto CJK
                "/usr/share/fonts/truetype/arphic/ukai.ttf",                                                    // Linux AR PL UKai
                "/usr/share/fonts/truetype/arphic/uming.ttc"                                                     // Linux AR PL UMing
        );

        for (String path : candidates) {
            if (StrUtil.isBlank(path)) continue;
            File f = new File(path);
            if (f.exists() && f.isFile()) {
                try {
                    return PDType0Font.load(document, f);
                } catch (Exception ignore) {
                    // 尝试下一个
                }
            }
        }
        // 回退：仅西文字体，中文会显示为方框
        return PDType1Font.HELVETICA;
    }

    // private PDFont resolveContentFont(PDDocument document) throws IOException {
    //     for (String path : buildFontCandidateList()) {
    //         if (StrUtil.isBlank(path)) {
    //             continue;
    //         }
    //         File fontFile = new File(path);
    //         if (fontFile.exists()) {
    //             return PDType0Font.load(document, fontFile, true);
    //         }
    //     }
    //     return PDType1Font.HELVETICA;
    // }

    private List<String> buildFontCandidateList() {
        List<String> candidates = new ArrayList<>();
        String winDir = System.getenv("WINDIR");
        if (StrUtil.isNotBlank(winDir)) {
            candidates.add(winDir + "\\\\Fonts\\\\msyh.ttc");
            candidates.add(winDir + "\\\\Fonts\\\\msyh.ttf");
            candidates.add(winDir + "\\\\Fonts\\\\msyhbd.ttc");
            candidates.add(winDir + "\\\\Fonts\\\\simhei.ttf");
            candidates.add(winDir + "\\\\Fonts\\\\simfang.ttf");
        }

        candidates.addAll(Arrays.asList(
                "/System/Library/Fonts/PingFang.ttc",
                "/System/Library/Fonts/STHeiti Light.ttc",
                "/System/Library/Fonts/STSongti.ttc",
                "/usr/share/fonts/truetype/wqy/wqy-zenhei.ttc",
                "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.otf",
                "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc"
        ));

        return candidates;
    }

    private void clearDefaultFlag(Long studentId) {
        LambdaUpdateWrapper<Resume> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Resume::getStudentId, studentId)
                .set(Resume::getIsDefault, 0);
        update(updateWrapper);
    }

    private Resume getOwnedResume(Long resumeId, Long studentId) {
        Resume resume = getById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }
        if (!Objects.equals(resume.getStudentId(), studentId)) {
            throw new RuntimeException("无权操作该简历");
        }
        return resume;
    }

    private void writeSection(PDPageContentStream contentStream, PDFont headingFont, PDFont bodyFont,
                              String title, String content, float maxWidth) throws IOException {
        if (StrUtil.isBlank(content)) {
            return;
        }

        contentStream.setFont(headingFont, 13);
        contentStream.showText(title + "：");
        contentStream.newLine();

        contentStream.setFont(bodyFont, 12);
        for (String line : wrapText(content, bodyFont, 12f, maxWidth)) {
            contentStream.showText(line);
            contentStream.newLine();
        }

        contentStream.newLine();
    }

    private List<String> wrapText(String text, PDFont font, float fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String rawLine : text.split("\\r?\\n")) {
            String sanitizedLine = sanitizeForFont(rawLine, font);
            if (StrUtil.isBlank(sanitizedLine)) {
                lines.add("");
                continue;
            }

            StringBuilder current = new StringBuilder();
            for (int i = 0; i < sanitizedLine.length(); i++) {
                char ch = sanitizedLine.charAt(i);
                current.append(ch);
                float width = measureText(font, fontSize, current.toString());
                if (width > maxWidth) {
                    current.deleteCharAt(current.length() - 1);
                    if (current.length() > 0) {
                        lines.add(current.toString());
                    }
                    current = new StringBuilder().append(ch);
                    if (measureText(font, fontSize, current.toString()) > maxWidth) {
                        lines.add(current.toString());
                        current.setLength(0);
                    }
                }
            }
            if (current.length() > 0) {
                lines.add(current.toString());
            }
        }
        return lines;
    }

    private float measureText(PDFont font, float fontSize, String text) throws IOException {
        if (StrUtil.isBlank(text)) {
            return 0F;
        }
        try {
            return font.getStringWidth(text) / 1000 * fontSize;
        } catch (IllegalArgumentException ex) {
            return Float.MAX_VALUE / 2;
        }
    }

    private String sanitizeForFont(String text, PDFont font) throws IOException {
        if (text == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String candidate = String.valueOf(text.charAt(i));
            try {
                font.getStringWidth(candidate);
                builder.append(candidate);
            } catch (IllegalArgumentException ex) {
                builder.append('?');
            }
        }
        return builder.toString();
    }
}
