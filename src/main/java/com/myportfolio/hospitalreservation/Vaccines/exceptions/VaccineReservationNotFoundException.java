package com.myportfolio.hospitalreservation.Vaccines.exceptions;

public class VaccineReservationNotFoundException extends RuntimeException {

    public VaccineReservationNotFoundException() {
        super("예방접종 예약 정보를 찾을 수 없습니다.");
    }
}
