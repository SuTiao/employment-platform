package com.university.employment.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 投递职位DTO
 */
@Data
public class JobApplicationDTO {
    
    /**
     * 职位ID
     */
    @NotNull(message = "职位ID不能为空")
    private Long jobId;
    
    /**
     * 简历ID
     */
    @NotNull(message = "简历ID不能为空")
    private Long resumeId;
    
    /**
     * 消息内容
     */
    private String message;
    
    /**
     * 附件URL
     */
    private String attachmentUrl;
}

