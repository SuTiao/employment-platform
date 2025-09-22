package com.university.employment.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 职位收藏表
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("job_favorite")
public class JobFavorite extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 学生ID
     */
    private Long studentId;

    /**
     * 职位ID
     */
    private Long jobId;
}

