package com.myportfolio.hospitalreservation.Vaccines.exceptions;

public class VaccineScheduleNotFoundException extends RuntimeException {

    public VaccineScheduleNotFoundException() {
        super("예방접종 일정을 찾을 수 없습니다.");
    }
}
