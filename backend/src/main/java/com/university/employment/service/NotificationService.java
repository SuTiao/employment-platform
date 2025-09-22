package com.university.employment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.university.employment.common.PageResult;
import com.university.employment.entity.Notification;

/**
 * 通知服务接口
 */
public interface NotificationService extends IService<Notification> {

    /**
     * 分页查询用户通知
     */
    PageResult<Notification> getUserNotificationPage(Long receiverId, Integer receiverType, Long current, Long size);

    /**
     * 标记通知为已读
     */
    void markAsRead(Long notificationId);

    /**
     * 批量标记通知为已读
     */
    void batchMarkAsRead(Long receiverId, Integer receiverType);

    /**
     * 获取未读通知数量
     */
    Integer getUnreadCount(Long receiverId, Integer receiverType);

    /**
     * 发送通知
     */
    void sendNotification(Long receiverId, Integer receiverType, String title, String content, Integer type, Long relatedId);
}

