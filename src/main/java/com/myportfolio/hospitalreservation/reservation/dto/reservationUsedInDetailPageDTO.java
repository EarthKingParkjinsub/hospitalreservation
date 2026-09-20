package com.myportfolio.hospitalreservation.reservation.dto;

import com.myportfolio.hospitalreservation.reservation.domain.ReservationStatus;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class reservationUsedInDetailPageDTO {
    private String reservationTime;
    private String status;
}

