package com.university.employment.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户类型枚举
 */
@Getter
@AllArgsConstructor
public enum UserType {
    STUDENT(1, "学生"),
    HR(2, "HR"),
    TEACHER(3, "教师"),
    ADMIN(4, "管理员");

    private final Integer code;
    private final String desc;

    public static UserType getByCode(Integer code) {
        for (UserType userType : values()) {
            if (userType.getCode().equals(code)) {
                return userType;
            }
        }
        return null;
    }
}

