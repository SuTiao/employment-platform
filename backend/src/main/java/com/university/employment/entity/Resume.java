package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 简历表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("resume")
public class Resume extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 简历标题
     */
    private String title;

    /**
     * 基本信息
     */
    private String basicInfo;

    /**
     * 教育经历
     */
    private String educationInfo;

    /**
     * 项目经历
     */
    private String projectInfo;

    /**
     * 技能信息
     */
    private String skillInfo;

    /**
     * 获奖信息
     */
    private String awardInfo;

    /**
     * 附件URL
     */
    private String attachmentUrl;

    /**
     * 完整度百分比
     */
    private Integer completeness;

    /**
     * 是否默认简历
     */
    private Integer isDefault;
}

