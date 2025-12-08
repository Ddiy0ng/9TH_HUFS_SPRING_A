package com.vitacheck.spring_a.global.apiPayload.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum CodeEnums {
    OK(200, "요청을 성공했습니다."),
    UPDATED(200, "수정을 성공했습니다."),
    CREATED(201, "생성을 성공했습니다.");

    private final int httpStatus;
    private final String message;
}
