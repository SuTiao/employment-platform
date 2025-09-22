package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 企业信息表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("company_info")
public class CompanyInfo extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 企业名称
     */
    private String companyName;

    /**
     * 企业代码
     */
    private String companyCode;

    /**
     * 行业
     */
    private String industry;

    /**
     * 企业规模
     */
    private String companySize;

    /**
     * 企业类型
     */
    private String companyType;

    /**
     * 地址
     */
    private String address;

    /**
     * 官网
     */
    private String website;

    /**
     * 企业描述
     */
    private String description;

    /**
     * 企业logo
     */
    private String logo;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 是否认证：0-未认证，1-已认证
     */
    private Integer isVerified;
}

