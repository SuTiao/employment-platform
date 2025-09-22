package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 企业资质审核表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("company_audit")
public class CompanyAudit extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 企业ID
     */
    private Long companyId;

    /**
     * 审核人ID（教师ID）
     */
    private Long auditorId;

    /**
     * 状态：1-待审核，2-已通过，3-已驳回
     */
    private Integer status;

    /**
     * 审核材料
     */
    private String auditMaterials;

    /**
     * 审核意见
     */
    private String auditOpinion;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime auditTime;
}

