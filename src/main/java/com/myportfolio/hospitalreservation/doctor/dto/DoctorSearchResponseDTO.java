package com.myportfolio.hospitalreservation.doctor.dto;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import lombok.Getter;

@Getter
public class DoctorSearchResponseDTO {

    private Long id;
    private String name;
    private String department;

    public DoctorSearchResponseDTO(Doctors doctor) {
        this.id = doctor.getId();
        this.name = doctor.getName();
        this.department = doctor.getDepartment();
    }
}
