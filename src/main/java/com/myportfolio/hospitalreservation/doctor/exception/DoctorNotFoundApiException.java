package com.myportfolio.hospitalreservation.doctor.exception;

public class DoctorNotFoundApiException extends RuntimeException {

    public DoctorNotFoundApiException() {
        super("의사 정보를 찾을 수 없습니다.");
    }
}