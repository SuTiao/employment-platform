package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 投递记录表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_application")
public class JobApplication extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 职位ID
     */
    private Long jobId;

    /**
     * 简历ID
     */
    private Long resumeId;

    /**
     * 状态：1-已投递，2-已查看，3-已邀约，4-已录用，5-已淘汰
     */
    private Integer status;

    /**
     * 消息内容
     */
    private String message;

    /**
     * 附件URL
     */
    private String attachmentUrl;
}

