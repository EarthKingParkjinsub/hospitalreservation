package com.myportfolio.hospitalreservation.vaccine.dto;

import com.myportfolio.hospitalreservation.vaccine.reservation.domain.VaccineReservationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VaccineReservationStatusUpdateRequestDTO {
    private VaccineReservationStatus status;
}
