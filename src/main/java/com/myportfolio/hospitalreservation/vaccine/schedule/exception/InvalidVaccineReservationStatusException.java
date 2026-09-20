package com.myportfolio.hospitalreservation.vaccine.schedule.exception;

public class InvalidVaccineReservationStatusException
        extends RuntimeException {

    public InvalidVaccineReservationStatusException() {
        super("현재 예약 상태에서는 해당 작업을 수행할 수 없습니다.");
    }
}
