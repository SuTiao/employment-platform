package com.university.employment.controller;

import com.university.employment.common.PageResult;
import com.university.employment.common.Result;
import com.university.employment.entity.Notification;
import com.university.employment.mapper.NotificationMapper;
import com.university.employment.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 通知控制器
 */
@RestController
@RequestMapping("/api/notification")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    /**
     * 分页查询用户通知
     */
    @GetMapping("/page")
    public Result<PageResult<Notification>> getUserNotificationPage(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestHeader("User-Id") Long userId,
            @RequestHeader("User-Type") Integer userType) {
        PageResult<Notification> result = notificationService.getUserNotificationPage(userId, userType, current, size);
        return Result.success(result);
    }

    /**
     * 标记通知为已读
     */
    @PutMapping("/{notificationId}/read")
    public Result<Void> markAsRead(@PathVariable Long notificationId,
                                  @RequestHeader("User-Id") Long userId) {
        notificationService.markAsRead(notificationId);
        return Result.success();
    }

    /**
     * 批量标记通知为已读
     */
    @PutMapping("/batch/read")
    public Result<Void> batchMarkAsRead(@RequestHeader("User-Id") Long userId,
                                       @RequestHeader("User-Type") Integer userType) {
        notificationService.batchMarkAsRead(userId, userType);
        return Result.success();
    }

    /**
     * 获取未读通知数量
     */
    @GetMapping("/unread-count")
    public Result<Integer> getUnreadCount(@RequestHeader("User-Id") Long userId,
                                         @RequestHeader("User-Type") Integer userType) {
        Integer count = notificationService.getUnreadCount(userId, userType);
        return Result.success(count);
    }
}

