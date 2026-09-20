package com.myportfolio.hospitalreservation.member.controller;

import com.myportfolio.hospitalreservation.member.dto.LoginRequestDTO;
import com.myportfolio.hospitalreservation.member.dto.LoginResponseDTO;
import com.myportfolio.hospitalreservation.member.service.MemberService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthApiController {

    private final MemberService memberService;

    @PostMapping("/tokens")
    public ResponseEntity<LoginResponseDTO> createToken(
            @RequestBody LoginRequestDTO loginRequestDTO,
            HttpServletResponse response
    ) {
        return memberService.login(loginRequestDTO, response);
    }
}
