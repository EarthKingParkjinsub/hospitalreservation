package com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions;

public class InvalidVaccineScheduleException extends RuntimeException {

    public InvalidVaccineScheduleException() {
        super("예약할 수 없는 백신 일정입니다.");
    }
}
