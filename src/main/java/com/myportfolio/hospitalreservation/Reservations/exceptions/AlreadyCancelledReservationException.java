package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class AlreadyCancelledReservationException extends RuntimeException {

    public AlreadyCancelledReservationException() {
        super("이미 취소된 예약입니다.");
    }
}