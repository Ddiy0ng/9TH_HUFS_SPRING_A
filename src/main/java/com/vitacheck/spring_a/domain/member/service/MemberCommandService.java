package com.vitacheck.spring_a.domain.member.service;

import com.vitacheck.spring_a.domain.member.dto.LoginRequestDto;
import com.vitacheck.spring_a.domain.member.dto.LoginResponseDto;
import com.vitacheck.spring_a.domain.member.dto.MemberRequestDto;
import com.vitacheck.spring_a.domain.member.entity.Member;
import com.vitacheck.spring_a.domain.member.repository.MemberRepository;
import com.vitacheck.spring_a.global.jwt.JwtTokenProvider;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class MemberCommandService {

    private final PasswordEncoder passwordEncoder;
    private final MemberRepository memberRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public void joinMember(MemberRequestDto memberRequestDto) {
        Member member = MemberConverter.toMember(memberRequestDto);
        member.encodedPassword(passwordEncoder.encode(memberRequestDto.getPassword()));
        memberRepository.save(member);
    }

    public LoginResponseDto loginMember(LoginRequestDto loginRequestDto) {
        Member member = memberRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(()-> new IllegalArgumentException("MEMBER_NOT_FOUND"));

        if(!passwordEncoder.matches(loginRequestDto.getPassword(), member.getPassword())) {
            throw new IllegalArgumentException("INVALID_PASSWORD");
        }

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                member.getEmail(), null,
                Collections.singleton(() -> member.getRole().name())
        );

        String accessToken = jwtTokenProvider.generateToken(authentication);

        return MemberConverter.toLoginResponseDto(
                member.getId(),
                accessToken
        );
    }
}
