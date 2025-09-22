package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 投递状态变更记录表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("application_status_log")
public class ApplicationStatusLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 投递ID
     */
    private Long applicationId;

    /**
     * 原状态
     */
    private Integer fromStatus;

    /**
     * 新状态
     */
    private Integer toStatus;

    /**
     * 操作人ID
     */
    private Long operatorId;

    /**
     * 操作人类型：1-学生，2-HR，3-教师，4-管理员
     */
    private Integer operatorType;

    /**
     * 备注
     */
    private String remark;
}

