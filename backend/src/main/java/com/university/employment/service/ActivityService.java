package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Activity;

/**
 * 活动服务接口
 */
public interface ActivityService extends IService<Activity> {

    /**
     * 分页查询活动列表
     */
    PageResult<Activity> getActivityPage(Long current, Long size, Integer type, String keyword);

    /**
     * 创建活动
     */
    void createActivity(Activity activity);

    /**
     * 更新活动
     */
    void updateActivity(Activity activity);

    /**
     * 报名活动
     */
    void registerActivity(Long activityId, Long participantId, Integer participantType);

    /**
     * 审核活动报名
     */
    void auditActivityRegistration(Long registrationId, Integer status, String remark);

    /**
     * 生成签到二维码
     */
    String generateCheckInQrCode(Long activityId);

    /**
     * 导出报名名单
     */
    byte[] exportRegistrationList(Long activityId);
}

