package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException() {
        super("예약 정보를 찾을 수 없습니다.");
    }
}