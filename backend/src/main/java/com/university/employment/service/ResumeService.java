package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.entity.Resume;

import java.util.List;

/**
 * 简历服务接口
 */
public interface ResumeService extends IService<Resume> {

    /**
     * 创建简历
     */
    void createResume(Resume resume);

    /**
     * 更新简历
     */
    void updateResume(Resume resume);

    /**
     * 获取学生简历列表
     */
    List<Resume> getStudentResumes(Long studentId);

    /**
     * 设置默认简历
     */
    void setDefaultResume(Long resumeId, Long studentId);

    /**
     * 计算简历完整度
     */
    Integer calculateCompleteness(Resume resume);

    /**
     * 导出简历PDF
     */
    byte[] exportResumePdf(Long resumeId);
}

