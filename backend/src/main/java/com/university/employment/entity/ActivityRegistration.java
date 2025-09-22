package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 活动报名表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("activity_registration")
public class ActivityRegistration extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 活动ID
     */
    private Long activityId;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 企业ID
     */
    private Long companyId;

    /**
     * 参与者类型：1-学生，2-企业
     */
    private Integer participantType;

    /**
     * 状态：1-待审核，2-已通过，3-已驳回
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;
}

