package com.myportfolio.hospitalreservation.Vaccines.exceptions;

public class AlreadyReservedVaccineException extends RuntimeException {

    public AlreadyReservedVaccineException() {
        super("이미 해당 날짜에 같은 백신을 예약했습니다.");
    }
}
