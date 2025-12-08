package com.vitacheck.spring_a.domain.member.enums;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum Gender {
    MALE(1),
    FEMALE(2),
    NONE(3);

    private final int code;

    Gender(int code) {
        this.code = code;
    }

    public static Gender fromCode(Integer code) {
        if (code == null) return NONE;
        return Arrays.stream(values())
                .filter(g -> g.code == code)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("잘못된 gender 값: " + code));
    }
}
