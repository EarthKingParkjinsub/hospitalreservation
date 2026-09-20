package com.myportfolio.hospitalreservation.Vaccines.DTO;

import com.myportfolio.hospitalreservation.Vaccines.Vaccine.Vaccines;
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
