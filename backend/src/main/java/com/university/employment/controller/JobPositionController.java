package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.dto.JobSearchDTO;
import com.university.employment.entity.JobPosition;
import com.university.employment.service.JobPositionService;
import com.university.employment.vo.JobPositionVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 职位控制器
 */
@RestController
@RequestMapping("/api/job")
public class JobPositionController {

    @Autowired
    private JobPositionService jobPositionService;

    /**
     * 分页查询职位列表
     */
    @PostMapping("/page")
    public Result<PageResult<JobPositionVO>> getJobPage(@RequestBody JobSearchDTO searchDTO,
                                                       @RequestHeader("User-Id") Long studentId) {
        PageResult<JobPositionVO> result = jobPositionService.getJobPage(searchDTO, studentId);
        return Result.success(result);
    }

    /**
     * 获取职位详情
     */
    @GetMapping("/{jobId}")
    public Result<JobPositionVO> getJobDetail(@PathVariable Long jobId,
                                             @RequestHeader("User-Id") Long studentId) {
        JobPositionVO result = jobPositionService.getJobDetail(jobId, studentId);
        return Result.success(result);
    }

    /**
     * 发布职位（HR端）
     */
    @PostMapping("/publish")
    public Result<Void> publishJob(@Valid @RequestBody JobPosition jobPosition,
                                  @RequestHeader("User-Id") Long hrId) {
        jobPosition.setHrId(hrId);
        jobPositionService.publishJob(jobPosition);
        return Result.success();
    }

    /**
     * 更新职位（HR端）
     */
    @PutMapping("/{jobId}")
    public Result<Void> updateJob(@PathVariable Long jobId,
                                 @Valid @RequestBody JobPosition jobPosition,
                                 @RequestHeader("User-Id") Long hrId) {
        jobPosition.setId(jobId);
        jobPosition.setHrId(hrId);
        jobPositionService.updateJob(jobPosition);
        return Result.success();
    }

    /**
     * 上下架职位（HR端）
     */
    @PutMapping("/{jobId}/status")
    public Result<Void> toggleJobStatus(@PathVariable Long jobId,
                                       @RequestParam Integer status,
                                       @RequestHeader("User-Id") Long hrId) {
        jobPositionService.toggleJobStatus(jobId, status);
        return Result.success();
    }

    /**
     * 复制职位（HR端）
     */
    @PostMapping("/{jobId}/copy")
    public Result<Void> copyJob(@PathVariable Long jobId,
                               @RequestHeader("User-Id") Long hrId) {
        jobPositionService.copyJob(jobId);
        return Result.success();
    }

    /**
     * 批量操作职位（HR端）
     */
    @PostMapping("/batch")
    public Result<Void> batchOperateJobs(@RequestBody Long[] jobIds,
                                        @RequestParam String operation,
                                        @RequestHeader("User-Id") Long hrId) {
        jobPositionService.batchOperateJobs(jobIds, operation);
        return Result.success();
    }
}

