package com.myportfolio.hospitalreservation.vaccine.dto;

import com.myportfolio.hospitalreservation.vaccine.domain.Vaccines;
import lombok.Getter;

import java.util.List;

@Getter
public class VaccineListDTO {

    private Long vaccineId;
    private String name;
    private String description;
    private Integer price;
    private List<VaccineScheduleDTO> schedules;

    public VaccineListDTO(Vaccines vaccine, List<VaccineScheduleDTO> schedules) {
        this.vaccineId = vaccine.getId();
        this.name = vaccine.getName();
        this.description = vaccine.getDescription();
        this.price = vaccine.getPrice();
        this.schedules = schedules;
    }
}
