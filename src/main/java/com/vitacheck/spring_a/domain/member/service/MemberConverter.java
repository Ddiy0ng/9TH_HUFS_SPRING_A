package com.vitacheck.spring_a.domain.member.service;

import com.vitacheck.spring_a.domain.member.dto.LoginResponseDto;
import com.vitacheck.spring_a.domain.member.dto.MemberInfoDto;
import com.vitacheck.spring_a.domain.member.dto.MemberRequestDto;
import com.vitacheck.spring_a.domain.member.entity.Member;
import com.vitacheck.spring_a.domain.member.enums.Gender;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;

public class MemberConverter {
    public static Member toMember(MemberRequestDto memberRequestDto) {
        LocalDate birth = LocalDate.of(memberRequestDto.getBirthYear(), memberRequestDto.getBirthMonth(), memberRequestDto.getBirthDay());

        return Member.builder()
                .name(memberRequestDto.getName())
                .email(memberRequestDto.getEmail())
                .password(memberRequestDto.getPassword()) // 일단 raw로 넣고 Service에서 인코딩 후 덮어씀
                .gender(Gender.fromCode(memberRequestDto.getGender()))
                .birth(birth)
                .address(memberRequestDto.getAddress())
                .specAddress(memberRequestDto.getSpecAddress())
                .role(memberRequestDto.getRole())
                .preferCategories(new ArrayList<>())
                .build();
    }

    public static LoginResponseDto toLoginResponseDto(Long memberId, String accessToken) {
        return LoginResponseDto.builder()
                .memberId(memberId)
                .accessToken(accessToken)
                .build();
    }

    public static MemberInfoDto toMemberInfoDto(Member member) {
        return MemberInfoDto.builder()
                .name(member.getName())
                .email(member.getEmail())
                .gender(member.getGender().toString())
                .build();
    }
}
