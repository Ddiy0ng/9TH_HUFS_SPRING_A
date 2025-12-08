package com.vitacheck.spring_a.domain.member.dto;

import com.vitacheck.spring_a.domain.member.enums.Role;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberRequestDto {
    @NotBlank
    private String name;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String password;

    @NotNull
    private Integer gender;

    @NotNull
    private Integer birthYear;

    @NotNull
    private Integer birthMonth;

    @NotNull
    private Integer birthDay;

    @Size(min = 5, max = 12)
    private String address;

    @Size(min = 5, max = 12)
    private String specAddress;

    private List<Integer> preferCategory = new ArrayList<>();

    @NotNull
    private Role role;
}
