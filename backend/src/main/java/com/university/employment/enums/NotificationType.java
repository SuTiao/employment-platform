package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 通知类型枚举
 */
@Getter
@AllArgsConstructor
public enum NotificationType {
    SYSTEM(1, "系统消息"),
    APPLICATION_STATUS(2, "投递状态"),
    ACTIVITY_REMINDER(3, "活动提醒");

    private final Integer code;
    private final String desc;

    public static NotificationType getByCode(Integer code) {
        for (NotificationType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

