package com.myportfolio.hospitalreservation.Vaccines.DTO;

import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.VaccineSchedule;
import lombok.Getter;

@Getter
public class VaccineScheduleDTO {

    private Long scheduleId;
    private String vaccinationDate;
    private Long stock;
    private boolean closed;

    public VaccineScheduleDTO(VaccineSchedule vaccineSchedule) {
        this.scheduleId = vaccineSchedule.getId();
        this.vaccinationDate = vaccineSchedule.getVaccinationDate().toString();
        this.stock = vaccineSchedule.getStock();
        this.closed = vaccineSchedule.getStock() <= 0;
    }
}
