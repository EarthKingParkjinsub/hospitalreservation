package com.myportfolio.hospitalreservation.Members.exceptions;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MemberExceptionHandler {

    @ExceptionHandler(DuplicateUsernameException.class)
    public String handleDuplicateUsername(
            DuplicateUsernameException e,
            Model model
    ) {
        model.addAttribute("errorMessage", e.getMessage());
        return "register";
    }

    @ExceptionHandler(PasswordMismatchException.class)
    public String handlePasswordMismatch(
            PasswordMismatchException e,
            Model model
    ) {
        model.addAttribute("errorMessage", e.getMessage());
        return "register";
    }
}