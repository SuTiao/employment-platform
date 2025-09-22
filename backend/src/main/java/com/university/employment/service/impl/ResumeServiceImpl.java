package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.entity.Resume;
import com.university.employment.mapper.ResumeMapper;
import com.university.employment.service.ResumeService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 简历服务实现类
 */
@Service
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, Resume> implements ResumeService {

    @Override
    @Transactional
    public void createResume(Resume resume) {
        // 计算完整度
        resume.setCompleteness(calculateCompleteness(resume));
        save(resume);
    }

    @Override
    @Transactional
    public void updateResume(Resume resume) {
        // 计算完整度
        resume.setCompleteness(calculateCompleteness(resume));
        updateById(resume);
    }

    @Override
    public Object getStudentResumes(Long studentId) {
        LambdaQueryWrapper<Resume> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Resume::getStudentId, studentId)
               .orderByDesc(Resume::getIsDefault)
               .orderByDesc(Resume::getCreateTime);
        
        return list(wrapper);
    }

    @Override
    @Transactional
    public void setDefaultResume(Long resumeId, Long studentId) {
        // 先取消所有默认简历
        LambdaUpdateWrapper<Resume> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Resume::getStudentId, studentId)
                    .set(Resume::getIsDefault, 0);
        update(updateWrapper);
        
        // 设置新的默认简历
        Resume resume = new Resume();
        resume.setId(resumeId);
        resume.setIsDefault(1);
        updateById(resume);
    }

    @Override
    public Integer calculateCompleteness(Resume resume) {
        int completeness = 0;
        
        // 基本信息 20%
        if (resume.getBasicInfo() != null && !resume.getBasicInfo().isEmpty()) {
            completeness += 20;
        }
        
        // 教育经历 25%
        if (resume.getEducationInfo() != null && !resume.getEducationInfo().isEmpty()) {
            completeness += 25;
        }
        
        // 项目经历 25%
        if (resume.getProjectInfo() != null && !resume.getProjectInfo().isEmpty()) {
            completeness += 25;
        }
        
        // 技能信息 15%
        if (resume.getSkillInfo() != null && !resume.getSkillInfo().isEmpty()) {
            completeness += 15;
        }
        
        // 获奖信息 15%
        if (resume.getAwardInfo() != null && !resume.getAwardInfo().isEmpty()) {
            completeness += 15;
        }
        
        return Math.min(completeness, 100);
    }

    @Override
    public byte[] exportResumePdf(Long resumeId) {
        // TODO: 实现PDF导出功能
        return new byte[0];
    }
}

