package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobSearchDTO;
import com.university.employment.entity.JobPosition;
import com.university.employment.vo.JobPositionVO;

/**
 * 职位服务接口
 */
public interface JobPositionService extends IService<JobPosition> {

    /**
     * 分页查询职位列表
     */
    PageResult<JobPositionVO> getJobPage(JobSearchDTO searchDTO, Long studentId);

    /**
     * 获取职位详情
     */
    JobPositionVO getJobDetail(Long jobId, Long studentId);

    /**
     * 增加浏览次数
     */
    void increaseViewCount(Long jobId);

    /**
     * 发布职位
     */
    void publishJob(JobPosition jobPosition);

    /**
     * 更新职位
     */
    void updateJob(JobPosition jobPosition);

    /**
     * 上下架职位
     */
    void toggleJobStatus(Long jobId, Integer status);

    /**
     * 复制职位
     */
    void copyJob(Long jobId);

    /**
     * 批量操作职位
     */
    void batchOperateJobs(Long[] jobIds, String operation);
}

