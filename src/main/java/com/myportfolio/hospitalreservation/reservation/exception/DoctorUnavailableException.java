package com.myportfolio.hospitalreservation.reservation.exception;

public class DoctorUnavailableException extends RuntimeException {

    public DoctorUnavailableException() {
        super("현재 진료 가능한 의사가 아닙니다.");
    }

}
