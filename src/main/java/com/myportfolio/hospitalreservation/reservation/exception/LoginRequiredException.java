package com.myportfolio.hospitalreservation.reservation.exception;

public class LoginRequiredException extends RuntimeException {

    public LoginRequiredException() {
        super("로그인이 필요합니다.");
    }
}
