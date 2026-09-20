package com.myportfolio.hospitalreservation.Members.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequestDTO {
    private String username;
    private String password;
    private String passwordConfirm;
    private String name;
    private String phone;

}
