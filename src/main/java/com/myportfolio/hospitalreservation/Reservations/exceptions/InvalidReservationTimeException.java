package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class InvalidReservationTimeException extends RuntimeException {

    public InvalidReservationTimeException() {
        super("예약할 수 없는 시간입니다.");
    }
}
