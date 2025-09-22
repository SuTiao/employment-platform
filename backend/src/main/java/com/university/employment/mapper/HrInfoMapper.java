package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.university.employment.entity.HrInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * HR信息Mapper接口
 */
@Mapper
public interface HrInfoMapper extends BaseMapper<HrInfo> {
}

