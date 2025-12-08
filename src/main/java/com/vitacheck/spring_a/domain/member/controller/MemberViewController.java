package com.vitacheck.spring_a.domain.member.controller;
/*
import com.vitacheck.spring_a.domain.member.dto.MemberRequestDto;
import com.vitacheck.spring_a.domain.member.service.MemberCommandService;
import com.vitacheck.spring_a.domain.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@RequiredArgsConstructor
@Controller
public class MemberViewController {

    private final MemberCommandService memberCommandService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/members/signup")
    public String signupPage(Model model) {
        model.addAttribute("memberDto", new MemberRequestDto());
        return "signup";
    }

    @PostMapping("/members/signup")
    public String signup(@Valid @ModelAttribute("memberDto") MemberRequestDto memberRequestDto, BindingResult bindingResult, Model model) {
        log.info("SIGNUP HIT");
        if(bindingResult.hasErrors()) {
            return "signup";
        }
        try {
            memberCommandService.joinMember(memberRequestDto);
            return "redirect:/login";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "signup";
        }
    }

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }
}

 */