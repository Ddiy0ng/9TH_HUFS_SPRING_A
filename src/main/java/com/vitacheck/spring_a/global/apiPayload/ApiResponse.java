package com.vitacheck.spring_a.global.apiPayload;

import com.vitacheck.spring_a.global.apiPayload.enums.CodeEnums;
import lombok.Builder;
import lombok.Getter;

@Getter @Builder
public class ApiResponse<T> {
    private boolean success;
    private String code;
    private String message;
    private T result;

    public static <T> ApiResponse<T> ok(CodeEnums code, T result) {
        return ApiResponse.<T>builder()
                .success(true)
                .code(code.name())
                .message(code.getMessage())
                .result(result)
                .build();
    }
}