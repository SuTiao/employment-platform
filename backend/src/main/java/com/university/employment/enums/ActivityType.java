package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 活动类型枚举
 */
@Getter
@AllArgsConstructor
public enum ActivityType {
    PRESENTATION(1, "宣讲会"),
    JOB_FAIR(2, "双选会");

    private final Integer code;
    private final String desc;

    public static ActivityType getByCode(Integer code) {
        for (ActivityType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        return null;
    }
}

