package com.github.paicoding.forum.api.model.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * 动态阅读类型枚举
 *
 * @author Hao.dev
 * @date 2024/10/29
 */
@Getter
public enum DynamicReadTypeEnum {
    NORMAL(0, "直接阅读"),
    LOGIN(1, "登录阅读"),
    TIME_READ(2, "限时阅读"),
    STAR_READ(3, "星球阅读"),
    PAY_READ(4, "付费阅读"),
    ;

    private Integer type;

    private String desc;

    DynamicReadTypeEnum(Integer type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static DynamicReadTypeEnum typeOf(Integer type) {
        for (DynamicReadTypeEnum t : values()) {
            if (Objects.equals(type, t.type)) {
                return t;
            }
        }
        return null;
    }
}
