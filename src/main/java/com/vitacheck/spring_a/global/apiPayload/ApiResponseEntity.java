package com.vitacheck.spring_a.global.apiPayload;

import com.vitacheck.spring_a.global.apiPayload.enums.CodeEnums;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;

@NoArgsConstructor
public class ApiResponseEntity {
    public static <T> ResponseEntity<ApiResponse<T>> of(CodeEnums code, T result) {
        return ResponseEntity.status(code.getHttpStatus())
                .body(ApiResponse.ok(code, result));
    }
}
