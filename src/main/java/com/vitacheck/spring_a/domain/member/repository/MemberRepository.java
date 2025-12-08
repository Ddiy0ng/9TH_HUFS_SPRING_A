package com.vitacheck.spring_a.domain.member.repository;

import com.vitacheck.spring_a.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
//    List<Member> findByNameAndDeletedAtIsNull(String name);
    Optional<Member> findByEmail(String email);
}
