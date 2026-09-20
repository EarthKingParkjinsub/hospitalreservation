package com.myportfolio.hospitalreservation.vaccine.schedule.exception;

public class VaccineScheduleNotFoundException extends RuntimeException {

    public VaccineScheduleNotFoundException() {
        super("해당 백신 일정을 찾을 수 없습니다.");
    }
}
