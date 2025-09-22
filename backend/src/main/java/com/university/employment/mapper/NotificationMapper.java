package com.university.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.university.employment.entity.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 通知Mapper接口
 */
@Mapper
public interface NotificationMapper extends BaseMapper<Notification> {

    /**
     * 分页查询用户通知
     */
    IPage<Notification> selectUserNotificationPage(Page<Notification> page, 
                                                  @Param("receiverId") Long receiverId, 
                                                  @Param("receiverType") Integer receiverType);

    /**
     * 标记通知为已读
     */
    int markAsRead(@Param("notificationId") Long notificationId);

    /**
     * 批量标记通知为已读
     */
    int batchMarkAsRead(@Param("receiverId") Long receiverId, @Param("receiverType") Integer receiverType);
}

