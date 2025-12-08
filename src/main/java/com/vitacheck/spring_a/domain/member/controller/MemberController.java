package com.vitacheck.spring_a.domain.member.controller;

import com.vitacheck.spring_a.domain.member.dto.LoginRequestDto;
import com.vitacheck.spring_a.domain.member.dto.LoginResponseDto;
import com.vitacheck.spring_a.domain.member.dto.MemberInfoDto;
import com.vitacheck.spring_a.domain.member.service.MemberCommandService;
import com.vitacheck.spring_a.domain.member.service.MemberService;
import com.vitacheck.spring_a.global.apiPayload.ApiResponse;
import com.vitacheck.spring_a.global.apiPayload.enums.CodeEnums;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
class MemberController {

    private final MemberCommandService memberCommandService;
    private final MemberService memberService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        return ResponseEntity.status(CodeEnums.OK.getHttpStatus())
                .body(ApiResponse.ok(CodeEnums.OK, memberCommandService.loginMember(loginRequestDto)));
    }

    @GetMapping("/info")
    @Operation(summary = "유저 내 정보 조회 API - 인증 필요",
            description = "유저가 내 정보를 조회하는 API입니다.",
            security = { @SecurityRequirement(name = "JWT TOKEN") }
    )
    public ResponseEntity<ApiResponse<MemberInfoDto>> getMyInfo(HttpServletRequest request) {
        return ResponseEntity.status(CodeEnums.OK.getHttpStatus())
                .body(ApiResponse.ok(CodeEnums.OK, memberService.getMemberInfo(request)));
    }
}