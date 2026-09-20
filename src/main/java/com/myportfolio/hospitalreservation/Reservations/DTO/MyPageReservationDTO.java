package com.myportfolio.hospitalreservation.Reservations.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MyPageReservationDTO {

    private Long reservationId;
    private String doctorName;
    private String department;
    private String displayName;
    private String reservationDate;
    private String reservationTime;
    private String status;

}