package com.university.employment.dto;

import lombok.Data;

/**
 * 职位搜索DTO
 */
@Data
public class JobSearchDTO {
    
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
     * 关键字
     */
    private String keyword;
    
    /**
     * 当前页
     */
    private Long current = 1L;
    
    /**
     * 每页大小
     */
    private Long size = 10L;
}

