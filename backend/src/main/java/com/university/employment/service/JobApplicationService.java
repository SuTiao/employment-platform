package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.entity.JobApplication;
import com.university.employment.vo.JobApplicationVO;

/**
 * 投递记录服务接口
 */
public interface JobApplicationService extends IService<JobApplication> {

    /**
     * 投递职位
     */
    void applyJob(JobApplicationDTO applicationDTO, Long studentId);

    /**
     * 分页查询学生投递记录
     */
    PageResult<JobApplicationVO> getStudentApplicationPage(Long studentId, Long current, Long size);

    /**
     * 分页查询HR端投递记录
     */
    PageResult<JobApplicationVO> getHrApplicationPage(Long hrId, Long current, Long size);

    /**
     * 更新投递状态
     */
    void updateApplicationStatus(Long applicationId, Integer status, String remark, Long operatorId, Integer operatorType);

    /**
     * 获取投递状态变更记录
     */
    PageResult<ApplicationStatusLog> getApplicationStatusLogs(Long applicationId, Long current, Long size);

    /**
     * 批量更新投递状态
     */
    void batchUpdateApplicationStatus(Long[] applicationIds, Integer status, String remark, Long operatorId, Integer operatorType);
}

