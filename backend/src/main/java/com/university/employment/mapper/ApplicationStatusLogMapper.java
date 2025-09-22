package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.ApplicationStatusLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 投递状态变更记录Mapper接口
 */
@Mapper
public interface ApplicationStatusLogMapper extends BaseMapper<ApplicationStatusLog> {
}

