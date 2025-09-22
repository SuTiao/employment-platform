package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.JobFavorite;
import org.apache.ibatis.annotations.Mapper;

/**
 * 职位收藏Mapper接口
 */
@Mapper
public interface JobFavoriteMapper extends BaseMapper<JobFavorite> {
}

