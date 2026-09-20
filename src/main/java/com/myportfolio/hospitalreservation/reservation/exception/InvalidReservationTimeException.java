package com.myportfolio.hospitalreservation.reservation.exception;

public class InvalidReservationTimeException extends RuntimeException {

    public InvalidReservationTimeException() {
        super("예약할 수 없는 시간입니다.");
    }
}
