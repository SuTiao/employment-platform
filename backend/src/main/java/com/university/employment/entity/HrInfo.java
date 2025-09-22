package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * HR信息表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("hr_info")
public class HrInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 企业ID
     */
    private Long companyId;

    /**
     * 部门
     */
    private String department;

    /**
     * 职位
     */
    private String position;

    /**
     * 工作电话
     */
    private String workPhone;

    /**
     * 工作邮箱
     */
    private String workEmail;
}

