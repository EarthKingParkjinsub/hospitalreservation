package com.myportfolio.hospitalreservation.Members.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponseDTO {

    private String message;
    private String token;
}
