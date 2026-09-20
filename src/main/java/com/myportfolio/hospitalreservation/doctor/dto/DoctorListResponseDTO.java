package com.myportfolio.hospitalreservation.doctor.dto;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import lombok.Getter;

@Getter
public class DoctorListResponseDTO {

    private Long id;
    private String name;
    private String specialty;

    public DoctorListResponseDTO(Doctors doctor) {
        this.id = doctor.getId();
        this.name = doctor.getName();
        this.specialty = doctor.getSpecialty();
    }
}
