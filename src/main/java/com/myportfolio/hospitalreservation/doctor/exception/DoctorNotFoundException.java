package com.myportfolio.hospitalreservation.doctor.exception;

public class DoctorNotFoundException extends RuntimeException{

    public DoctorNotFoundException() {
        super("의사 정보를 찾을 수 없습니다.");
    }
}
