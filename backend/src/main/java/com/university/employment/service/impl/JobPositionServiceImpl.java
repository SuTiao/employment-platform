package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobSearchDTO;
import com.university.employment.entity.JobPosition;
import com.university.employment.enums.ApplicationStatus;
import com.university.employment.mapper.JobPositionMapper;
import com.university.employment.service.JobPositionService;
import com.university.employment.vo.JobPositionVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 职位服务实现类
 */
@Service
public class JobPositionServiceImpl extends ServiceImpl<JobPositionMapper, JobPosition> implements JobPositionService {

    @Override
    public PageResult<JobPositionVO> getJobPage(JobSearchDTO searchDTO, Long studentId) {
        Page<JobPosition> page = new Page<>(searchDTO.getCurrent(), searchDTO.getSize());
        
        Map<String, Object> params = new HashMap<>();
        params.put("industry", searchDTO.getIndustry());
        params.put("city", searchDTO.getCity());
        params.put("salaryMin", searchDTO.getSalaryMin());
        params.put("salaryMax", searchDTO.getSalaryMax());
        params.put("educationRequirement", searchDTO.getEducationRequirement());
        params.put("keyword", searchDTO.getKeyword());
        
        IPage<JobPosition> jobPage = baseMapper.selectJobPage(page, params);
        
        List<JobPositionVO> voList = jobPage.getRecords().stream().map(job -> {
            JobPositionVO vo = new JobPositionVO();
            BeanUtils.copyProperties(job, vo);
            // TODO: 设置收藏状态
            vo.setIsFavorite(false);
            return vo;
        }).collect(Collectors.toList());
        
        return new PageResult<>(voList, jobPage.getTotal(), jobPage.getCurrent(), jobPage.getSize());
    }

    @Override
    public JobPositionVO getJobDetail(Long jobId, Long studentId) {
        JobPosition job = getById(jobId);
        if (job == null) {
            throw new RuntimeException("职位不存在");
        }
        
        JobPositionVO vo = new JobPositionVO();
        BeanUtils.copyProperties(job, vo);
        // TODO: 设置收藏状态
        vo.setIsFavorite(false);
        
        // 增加浏览次数
        increaseViewCount(jobId);
        
        return vo;
    }

    @Override
    @Transactional
    public void increaseViewCount(Long jobId) {
        baseMapper.increaseViewCount(jobId);
    }

    @Override
    @Transactional
    public void publishJob(JobPosition jobPosition) {
        jobPosition.setStatus(1);
        jobPosition.setViewCount(0);
        jobPosition.setApplyCount(0);
        save(jobPosition);
    }

    @Override
    @Transactional
    public void updateJob(JobPosition jobPosition) {
        updateById(jobPosition);
    }

    @Override
    @Transactional
    public void toggleJobStatus(Long jobId, Integer status) {
        JobPosition job = new JobPosition();
        job.setId(jobId);
        job.setStatus(status);
        updateById(job);
    }

    @Override
    @Transactional
    public void copyJob(Long jobId) {
        JobPosition originalJob = getById(jobId);
        if (originalJob == null) {
            throw new RuntimeException("原职位不存在");
        }
        
        JobPosition newJob = new JobPosition();
        BeanUtils.copyProperties(originalJob, newJob);
        newJob.setId(null);
        newJob.setTitle(originalJob.getTitle() + "_副本");
        newJob.setStatus(0);
        newJob.setViewCount(0);
        newJob.setApplyCount(0);
        save(newJob);
    }

    @Override
    @Transactional
    public void batchOperateJobs(Long[] jobIds, String operation) {
        for (Long jobId : jobIds) {
            switch (operation) {
                case "online":
                    toggleJobStatus(jobId, 1);
                    break;
                case "offline":
                    toggleJobStatus(jobId, 0);
                    break;
                case "delete":
                    removeById(jobId);
                    break;
                default:
                    throw new RuntimeException("不支持的操作类型");
            }
        }
    }
}

