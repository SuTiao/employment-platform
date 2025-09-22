package com.university.employment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Activity;
import com.university.employment.entity.ActivityRegistration;
import com.university.employment.mapper.ActivityMapper;
import com.university.employment.mapper.ActivityRegistrationMapper;
import com.university.employment.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * 活动服务实现类
 */
@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {

    @Autowired
    private ActivityRegistrationMapper registrationMapper;

    @Override
    public PageResult<Activity> getActivityPage(Long current, Long size, Integer type, String keyword) {
        Page<Activity> page = new Page<>(current, size);
        
        Map<String, Object> params = new HashMap<>();
        params.put("type", type);
        params.put("keyword", keyword);
        
        IPage<Activity> activityPage = baseMapper.selectActivityPage(page, params);
        
        return new PageResult<>(activityPage.getRecords(), activityPage.getTotal(), 
                               activityPage.getCurrent(), activityPage.getSize());
    }

    @Override
    @Transactional
    public void createActivity(Activity activity) {
        activity.setStatus(1);
        activity.setCurrentParticipants(0);
        save(activity);
    }

    @Override
    @Transactional
    public void updateActivity(Activity activity) {
        updateById(activity);
    }

    @Override
    @Transactional
    public void registerActivity(Long activityId, Long participantId, Integer participantType) {
        // 检查是否已经报名
        LambdaQueryWrapper<ActivityRegistration> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ActivityRegistration::getActivityId, activityId);
        
        if (participantType == 1) {
            wrapper.eq(ActivityRegistration::getStudentId, participantId);
        } else {
            wrapper.eq(ActivityRegistration::getCompanyId, participantId);
        }
        
        if (registrationMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("您已经报名过该活动");
        }
        
        // 创建报名记录
        ActivityRegistration registration = new ActivityRegistration();
        registration.setActivityId(activityId);
        registration.setParticipantType(participantType);
        registration.setStatus(1); // 待审核
        
        if (participantType == 1) {
            registration.setStudentId(participantId);
        } else {
            registration.setCompanyId(participantId);
        }
        
        registrationMapper.insert(registration);
        
        // 增加活动参与人数
        baseMapper.increaseParticipants(activityId);
    }

    @Override
    @Transactional
    public void auditActivityRegistration(Long registrationId, Integer status, String remark) {
        ActivityRegistration registration = registrationMapper.selectById(registrationId);
        if (registration == null) {
            throw new RuntimeException("报名记录不存在");
        }
        
        registration.setStatus(status);
        registration.setRemark(remark);
        registrationMapper.updateById(registration);
    }

    @Override
    public String generateCheckInQrCode(Long activityId) {
        // TODO: 实现二维码生成功能
        return "qr_code_" + activityId;
    }

    @Override
    public byte[] exportRegistrationList(Long activityId) {
        // TODO: 实现导出功能
        return new byte[0];
    }
}

