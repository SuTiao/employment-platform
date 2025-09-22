package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 投递状态枚举
 */
@Getter
@AllArgsConstructor
public enum ApplicationStatus {
    APPLIED(1, "已投递"),
    VIEWED(2, "已查看"),
    INVITED(3, "已邀约"),
    HIRED(4, "已录用"),
    REJECTED(5, "已淘汰");

    private final Integer code;
    private final String desc;

    public static ApplicationStatus getByCode(Integer code) {
        for (ApplicationStatus status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }
}

