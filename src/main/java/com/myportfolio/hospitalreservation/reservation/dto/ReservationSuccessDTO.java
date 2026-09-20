package com.myportfolio.hospitalreservation.reservation.dto;

import com.myportfolio.hospitalreservation.reservation.domain.Reservations;
import lombok.Getter;

@Getter
public class ReservationSuccessDTO {

    private Long reservationId;
    private String doctorName;
    private String department;
    private String reservationDate;
    private String reservationTime;
    private String status;

    public ReservationSuccessDTO(Reservations reservation) {
        this.reservationId = reservation.getId();
        this.doctorName = reservation.getDoctor().getName();
        this.department = reservation.getDoctor().getDepartment();
        this.reservationDate = reservation.getReservationDate().toString();
        this.reservationTime = reservation.getReservationTime().toString();
        this.status = reservation.getStatus().name();
    }
}
