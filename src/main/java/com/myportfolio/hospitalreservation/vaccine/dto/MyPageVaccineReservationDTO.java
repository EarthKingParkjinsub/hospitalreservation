package com.myportfolio.hospitalreservation.vaccine.dto;

import com.myportfolio.hospitalreservation.vaccine.reservation.domain.VaccineReservation;
import lombok.Getter;

@Getter
public class MyPageVaccineReservationDTO {

    private Long reservationId;
    private String vaccineName;
    private String vaccinationDate;
    private Integer price;
    private String status;

    public MyPageVaccineReservationDTO(VaccineReservation reservation) {
        this.reservationId = reservation.getId();
        this.vaccineName = reservation.getVaccineSchedule().getVaccine().getName();
        this.vaccinationDate = reservation.getVaccineSchedule().getVaccinationDate().toString();
        this.price = reservation.getVaccineSchedule().getVaccine().getPrice();
        this.status = reservation.getStatus().name();
    }
}
