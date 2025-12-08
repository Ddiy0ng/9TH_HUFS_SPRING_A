package com.vitacheck.spring_a.domain.member.service;

import com.vitacheck.spring_a.domain.member.dto.MemberInfoDto;
import com.vitacheck.spring_a.domain.member.entity.Member;
import com.vitacheck.spring_a.domain.member.repository.MemberRepository;
import com.vitacheck.spring_a.global.jwt.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional(readOnly = true)
    public MemberInfoDto getMemberInfo(HttpServletRequest request){
        Authentication authentication = jwtTokenProvider.extractAuthentication(request);
        String email = authentication.getName();

        Member member = memberRepository.findByEmail(email)
                .orElseThrow(()-> new IllegalArgumentException("MEMBER_NOT_FOUND"));
        return MemberConverter.toMemberInfoDto(member);
    }

}
