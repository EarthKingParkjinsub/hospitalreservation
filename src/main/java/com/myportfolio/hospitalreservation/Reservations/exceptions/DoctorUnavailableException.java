package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class DoctorUnavailableException extends RuntimeException {

    public DoctorUnavailableException() {
        super("현재 진료 가능한 의사가 아닙니다.");
    }

}
