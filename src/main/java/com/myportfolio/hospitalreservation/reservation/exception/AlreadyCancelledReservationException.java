package com.myportfolio.hospitalreservation.reservation.exception;

public class AlreadyCancelledReservationException extends RuntimeException {

    public AlreadyCancelledReservationException() {
        super("이미 취소된 예약입니다.");
    }
}