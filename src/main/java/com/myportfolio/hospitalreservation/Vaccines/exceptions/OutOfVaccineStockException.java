package com.myportfolio.hospitalreservation.Vaccines.exceptions;

public class OutOfVaccineStockException extends RuntimeException {

    public OutOfVaccineStockException() {
        super("잘못된 날짜거나 잔여 백신이 없어 예약할 수 없습니다.");
    }
}
