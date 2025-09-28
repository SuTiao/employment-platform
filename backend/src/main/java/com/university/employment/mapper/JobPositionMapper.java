package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.JobPosition;
import com.university.employment.vo.JobPositionVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 职位Mapper接口
 */
@Mapper
public interface JobPositionMapper extends BaseMapper<JobPosition> {

    /**
     * 分页查询职位列表（带筛选条件）
     */
    IPage<JobPositionVO> selectJobPage(Page<JobPositionVO> page,
                                      @Param("studentId") Long studentId,
                                      @Param("params") Map<String, Object> params);

    /**
     * 查询职位详情
     */
    JobPositionVO selectJobDetail(@Param("jobId") Long jobId,
                                  @Param("studentId") Long studentId);

    /**
     * 增加浏览次数
     */
    int increaseViewCount(@Param("jobId") Long jobId);

    /**
     * 增加投递次数
     */
    int increaseApplyCount(@Param("jobId") Long jobId);
}

