package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 职位表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_position")
public class JobPosition extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 企业ID
     */
    private Long companyId;

    /**
     * HR ID
     */
    private Long hrId;

    /**
     * 职位标题
     */
    private String title;

    /**
     * 行业
     */
    private String industry;

    /**
     * 城市
     */
    private String city;

    /**
     * 最低薪资
     */
    private Integer salaryMin;

    /**
     * 最高薪资
     */
    private Integer salaryMax;

    /**
     * 学历要求
     */
    private String educationRequirement;

    /**
     * 工作经验要求
     */
    private String workExperience;

    /**
     * 工作类型
     */
    private String jobType;

    /**
     * 职位描述
     */
    private String description;

    /**
     * 任职要求
     */
    private String requirements;

    /**
     * 福利待遇
     */
    private String benefits;

    /**
     * 截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deadline;

    /**
     * 状态：0-下架，1-上架
     */
    private Integer status;

    /**
     * 浏览次数
     */
    private Integer viewCount;

    /**
     * 投递次数
     */
    private Integer applyCount;
}

