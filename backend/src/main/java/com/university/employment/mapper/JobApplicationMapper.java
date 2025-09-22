package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.JobApplication;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 投递记录Mapper接口
 */
@Mapper
public interface JobApplicationMapper extends BaseMapper<JobApplication> {

    /**
     * 分页查询投递记录
     */
    IPage<JobApplication> selectApplicationPage(Page<JobApplication> page, @Param("params") Map<String, Object> params);

    /**
     * 查询学生投递记录
     */
    IPage<JobApplication> selectStudentApplicationPage(Page<JobApplication> page, @Param("studentId") Long studentId);

    /**
     * 查询HR端投递记录
     */
    IPage<JobApplication> selectHrApplicationPage(Page<JobApplication> page, @Param("hrId") Long hrId);
}

