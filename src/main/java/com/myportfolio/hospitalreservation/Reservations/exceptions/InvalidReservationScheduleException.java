package com.myportfolio.hospitalreservation.Reservations.exceptions;

public class InvalidReservationScheduleException extends RuntimeException {

    public InvalidReservationScheduleException() {
        super("예약할 수 없는 날짜 또는 시간입니다.");
    }
}
