package com.myportfolio.hospitalreservation.Vaccines.DTO;

import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservation;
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
