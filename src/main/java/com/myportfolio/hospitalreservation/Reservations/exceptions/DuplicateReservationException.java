package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class DuplicateReservationException extends RuntimeException {

    public DuplicateReservationException() {
        super("이미 예약된 시간입니다.");
    }

    public DuplicateReservationException(String message) {
        super(message);
    }
}