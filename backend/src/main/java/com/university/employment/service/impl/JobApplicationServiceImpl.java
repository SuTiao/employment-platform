package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.entity.JobApplication;
import com.university.employment.enums.ApplicationStatus;
import com.university.employment.mapper.ApplicationStatusLogMapper;
import com.university.employment.mapper.JobApplicationMapper;
import com.university.employment.mapper.JobPositionMapper;
import com.university.employment.service.JobApplicationService;
import com.university.employment.vo.JobApplicationVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 投递记录服务实现类
 */
@Service
public class JobApplicationServiceImpl extends ServiceImpl<JobApplicationMapper, JobApplication> implements JobApplicationService {

    @Autowired
    private ApplicationStatusLogMapper statusLogMapper;

    @Autowired
    private JobPositionMapper jobPositionMapper;

    @Override
    @Transactional
    public void applyJob(JobApplicationDTO applicationDTO, Long studentId) {
        // 检查是否已经投递过
        LambdaQueryWrapper<JobApplication> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(JobApplication::getStudentId, studentId)
               .eq(JobApplication::getJobId, applicationDTO.getJobId());
        
        if (count(wrapper) > 0) {
            throw new RuntimeException("您已经投递过该职位");
        }
        
        // 创建投递记录
        JobApplication application = new JobApplication();
        application.setStudentId(studentId);
        application.setJobId(applicationDTO.getJobId());
        application.setResumeId(applicationDTO.getResumeId());
        application.setStatus(ApplicationStatus.APPLIED.getCode());
        application.setMessage(applicationDTO.getMessage());
        application.setAttachmentUrl(applicationDTO.getAttachmentUrl());
        
        save(application);
        
        // 增加职位投递次数
        jobPositionMapper.increaseApplyCount(applicationDTO.getJobId());
        
        // 记录状态变更日志
        recordStatusLog(application.getId(), null, ApplicationStatus.APPLIED.getCode(), 
                       studentId, 1, "学生投递");
    }

    @Override
    public PageResult<JobApplicationVO> getStudentApplicationPage(Long studentId, Long current, Long size) {
        Page<JobApplication> page = new Page<>(current, size);
        IPage<JobApplication> applicationPage = baseMapper.selectStudentApplicationPage(page, studentId);
        
        List<JobApplicationVO> voList = applicationPage.getRecords().stream().map(application -> {
            JobApplicationVO vo = new JobApplicationVO();
            BeanUtils.copyProperties(application, vo);
            vo.setStatusDesc(ApplicationStatus.getByCode(application.getStatus()).getDesc());
            return vo;
        }).collect(Collectors.toList());
        
        return new PageResult<>(voList, applicationPage.getTotal(), applicationPage.getCurrent(), applicationPage.getSize());
    }

    @Override
    public PageResult<JobApplicationVO> getHrApplicationPage(Long hrId, Long current, Long size) {
        Page<JobApplication> page = new Page<>(current, size);
        IPage<JobApplication> applicationPage = baseMapper.selectHrApplicationPage(page, hrId);
        
        List<JobApplicationVO> voList = applicationPage.getRecords().stream().map(application -> {
            JobApplicationVO vo = new JobApplicationVO();
            BeanUtils.copyProperties(application, vo);
            vo.setStatusDesc(ApplicationStatus.getByCode(application.getStatus()).getDesc());
            return vo;
        }).collect(Collectors.toList());
        
        return new PageResult<>(voList, applicationPage.getTotal(), applicationPage.getCurrent(), applicationPage.getSize());
    }

    @Override
    @Transactional
    public void updateApplicationStatus(Long applicationId, Integer status, String remark, Long operatorId, Integer operatorType) {
        JobApplication application = getById(applicationId);
        if (application == null) {
            throw new RuntimeException("投递记录不存在");
        }
        
        Integer oldStatus = application.getStatus();
        application.setStatus(status);
        updateById(application);
        
        // 记录状态变更日志
        recordStatusLog(applicationId, oldStatus, status, operatorId, operatorType, remark);
    }

    @Override
    public PageResult<ApplicationStatusLog> getApplicationStatusLogs(Long applicationId, Long current, Long size) {
        Page<ApplicationStatusLog> page = new Page<>(current, size);
        LambdaQueryWrapper<ApplicationStatusLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ApplicationStatusLog::getApplicationId, applicationId)
               .orderByDesc(ApplicationStatusLog::getCreateTime);
        
        IPage<ApplicationStatusLog> logPage = statusLogMapper.selectPage(page, wrapper);
        
        return new PageResult<>(logPage.getRecords(), logPage.getTotal(), logPage.getCurrent(), logPage.getSize());
    }

    @Override
    @Transactional
    public void batchUpdateApplicationStatus(Long[] applicationIds, Integer status, String remark, Long operatorId, Integer operatorType) {
        for (Long applicationId : applicationIds) {
            updateApplicationStatus(applicationId, status, remark, operatorId, operatorType);
        }
    }

    /**
     * 记录状态变更日志
     */
    private void recordStatusLog(Long applicationId, Integer fromStatus, Integer toStatus, 
                                Long operatorId, Integer operatorType, String remark) {
        ApplicationStatusLog log = new ApplicationStatusLog();
        log.setApplicationId(applicationId);
        log.setFromStatus(fromStatus);
        log.setToStatus(toStatus);
        log.setOperatorId(operatorId);
        log.setOperatorType(operatorType);
        log.setRemark(remark);
        statusLogMapper.insert(log);
    }
}

