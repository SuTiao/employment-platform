package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.Activity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * 活动Mapper接口
 */
@Mapper
public interface ActivityMapper extends BaseMapper<Activity> {

    /**
     * 分页查询活动列表
     */
    IPage<Activity> selectActivityPage(Page<Activity> page, @Param("params") Map<String, Object> params);

    /**
     * 增加参与人数
     */
    int increaseParticipants(@Param("activityId") Long activityId);
}

