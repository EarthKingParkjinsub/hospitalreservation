package com.myportfolio.hospitalreservation.Vaccines.DTO;

import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservation;
import lombok.Getter;

@Getter
public class VaccineReservationSuccessDTO {

    private Long reservationId;
    private String vaccineName;
    private String vaccinationDate;
    private Integer price;
    private String memberName;
    private String status;

    public VaccineReservationSuccessDTO(VaccineReservation reservation) {
        this.reservationId = reservation.getId();
        this.vaccineName = reservation.getVaccineSchedule().getVaccine().getName();
        this.vaccinationDate = reservation.getVaccineSchedule().getVaccinationDate().toString();
        this.price = reservation.getVaccineSchedule().getVaccine().getPrice();
        this.memberName = reservation.getMember().getName();
        this.status = reservation.getStatus().name();
    }
}
