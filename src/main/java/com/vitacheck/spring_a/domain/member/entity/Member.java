package com.vitacheck.spring_a.domain.member.entity;

import com.vitacheck.spring_a.domain.member.enums.Gender;
import com.vitacheck.spring_a.domain.member.enums.Role;
import com.vitacheck.spring_a.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;

@Entity
@Builder
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
@Table(name = "member")
public class Member extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(nullable = false)
    private String password;

    @Column(name = "gender", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Gender gender = Gender.NONE;

    @Column(name = "birth", nullable = false)
    private LocalDate birth;

    // 템플릿이 text로 받으므로 String으로 맞춤
    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "spec_address", nullable = false, length = 255)
    private String specAddress;

    @Builder.Default
    @Column(nullable = false)
    private Integer point = 0;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "role", nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

//    @Column(name = "phone_number")
//    private String phoneNumber;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "member_prefer_category",
            joinColumns = @JoinColumn(name = "member_id")
    )
    @Column(name = "category_code", nullable = false)
    @Builder.Default
    private List<Integer> preferCategories = new ArrayList<>();

    public void encodedPassword(String encodedPassword) {
        this.password = encodedPassword;
    }
}
