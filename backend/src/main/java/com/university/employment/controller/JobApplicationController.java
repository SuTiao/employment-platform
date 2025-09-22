package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.dto.JobApplicationDTO;
import com.university.employment.entity.ApplicationStatusLog;
import com.university.employment.service.JobApplicationService;
import com.university.employment.vo.JobApplicationVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 投递记录控制器
 */
@RestController
@RequestMapping("/api/application")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    /**
     * 投递职位（学生端）
     */
    @PostMapping("/apply")
    public Result<Void> applyJob(@Valid @RequestBody JobApplicationDTO applicationDTO,
                                @RequestHeader("User-Id") Long studentId) {
        jobApplicationService.applyJob(applicationDTO, studentId);
        Result<Void> result = Result.success();
        result.setMessage("投递成功");
        return result;
    }

    /**
     * 分页查询学生投递记录
     */
    @GetMapping("/student/page")
    public Result<PageResult<JobApplicationVO>> getStudentApplicationPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestHeader("User-Id") Long studentId) {
        PageResult<JobApplicationVO> result = jobApplicationService.getStudentApplicationPage(studentId, current, size);
        return Result.success(result);
    }

    /**
     * 分页查询HR端投递记录
     */
    @GetMapping("/hr/page")
    public Result<PageResult<JobApplicationVO>> getHrApplicationPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestHeader("User-Id") Long hrId) {
        PageResult<JobApplicationVO> result = jobApplicationService.getHrApplicationPage(hrId, current, size);
        return Result.success(result);
    }

    /**
     * 更新投递状态（HR端）
     */
    @PutMapping("/{applicationId}/status")
    public Result<Void> updateApplicationStatus(@PathVariable Long applicationId,
                                               @RequestParam Integer status,
                                               @RequestParam(required = false) String remark,
                                               @RequestHeader("User-Id") Long hrId) {
        jobApplicationService.updateApplicationStatus(applicationId, status, remark, hrId, 2);
        return Result.success();
    }

    /**
     * 获取投递状态变更记录
     */
    @GetMapping("/{applicationId}/logs")
    public Result<PageResult<ApplicationStatusLog>> getApplicationStatusLogs(
            @PathVariable Long applicationId,
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size) {
        PageResult<ApplicationStatusLog> result = jobApplicationService.getApplicationStatusLogs(applicationId, current, size);
        return Result.success(result);
    }

    /**
     * 批量更新投递状态（HR端）
     */
    @PostMapping("/batch/status")
    public Result<Void> batchUpdateApplicationStatus(@RequestBody Long[] applicationIds,
                                                    @RequestParam Integer status,
                                                    @RequestParam(required = false) String remark,
                                                    @RequestHeader("User-Id") Long hrId) {
        jobApplicationService.batchUpdateApplicationStatus(applicationIds, status, remark, hrId, 2);
        return Result.success();
    }
}

