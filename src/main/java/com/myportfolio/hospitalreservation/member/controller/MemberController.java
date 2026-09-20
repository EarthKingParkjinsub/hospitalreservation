package com.myportfolio.hospitalreservation.member.controller;

import com.myportfolio.hospitalreservation.member.dto.RegisterRequestDTO;
import com.myportfolio.hospitalreservation.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/registerPage")
    String registerPage() {
        return "register.html";
    }

    @GetMapping("/login")
    String loginPage() {
        return "login.html";
    }

    @PostMapping("/register")
    String register(@ModelAttribute RegisterRequestDTO registerRequestDTO) {
        memberService.createMember(registerRequestDTO);
        return "redirect:/login";
    }
}
