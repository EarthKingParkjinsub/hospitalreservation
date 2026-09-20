package com.myportfolio.hospitalreservation.vaccine.schedule.exception;

public class VaccineCancellationDeadlineException
        extends RuntimeException {

    public VaccineCancellationDeadlineException() {
        super("접종 2시간 전부터는 예약을 취소할 수 없습니다.");
    }
}
