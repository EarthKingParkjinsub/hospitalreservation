package com.myportfolio.hospitalreservation.Reservations.admin.exceptions;

public class InvalidReservationStatusException extends RuntimeException {

    public InvalidReservationStatusException() {
        super("현재 예약 상태에서는 해당 작업을 수행할 수 없습니다.");
    }
}