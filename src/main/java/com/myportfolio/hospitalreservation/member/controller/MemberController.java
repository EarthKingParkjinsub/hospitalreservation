package com.myportfolio.hospitalreservation.member.controller;

import com.myportfolio.hospitalreservation.member.service.MemberService;
import com.myportfolio.hospitalreservation.security.JwtUtil;
import com.myportfolio.hospitalreservation.member.dto.LoginRequestDTO;
import com.myportfolio.hospitalreservation.member.dto.LoginResponseDTO;
import com.myportfolio.hospitalreservation.member.dto.MyPageViewDTO;
import com.myportfolio.hospitalreservation.member.dto.RegisterRequestDTO;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.model.IModel;

import java.time.LocalDate;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;
    private final AuthenticationManager authenticationManager;


    @GetMapping("/registerPage")
    String registerPage(){
        return "register.html";

    }

    @GetMapping("/login")
    String loginPage(){
        return "login.html";

    }





    @PostMapping("/api/login/jwt")
    @ResponseBody
    public ResponseEntity<LoginResponseDTO> loginJwt(
            @RequestBody LoginRequestDTO loginRequestDTO,
            HttpServletResponse response
    ) {
        return memberService.login(loginRequestDTO, response);
    }


    @PostMapping("/api/register")
    String register(@ModelAttribute RegisterRequestDTO registerRequestDTO){

        memberService.createMember(registerRequestDTO);



        return "redirect:/login";

    }


}
