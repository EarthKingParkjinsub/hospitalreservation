package com.myportfolio.hospitalreservation.Vaccines.exceptions;

public class UnauthorizedVaccineReservationAccessException extends RuntimeException {

    public UnauthorizedVaccineReservationAccessException() {
        super("본인의 예방접종 예약만 처리할 수 있습니다.");
    }
}
