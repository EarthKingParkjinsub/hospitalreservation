package com.myportfolio.hospitalreservation.member.controller;

import com.myportfolio.hospitalreservation.member.dto.RegisterRequestDTO;
import com.myportfolio.hospitalreservation.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberApiController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<Void> createMember(
            @RequestBody RegisterRequestDTO registerRequestDTO
    ) {
        memberService.createMember(registerRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
