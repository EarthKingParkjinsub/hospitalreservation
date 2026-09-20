package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class UnauthorizedReservationAccessException extends RuntimeException {

    public UnauthorizedReservationAccessException() {
        super("본인의 예약 정보만 조회할 수 있습니다.");
    }
}