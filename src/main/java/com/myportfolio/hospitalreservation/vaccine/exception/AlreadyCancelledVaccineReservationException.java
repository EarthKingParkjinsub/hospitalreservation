package com.myportfolio.hospitalreservation.vaccine.exception;

public class AlreadyCancelledVaccineReservationException extends RuntimeException {

    public AlreadyCancelledVaccineReservationException() {
        super("이미 취소된 예방접종 예약입니다.");
    }
}
