package com.myportfolio.hospitalreservation.Doctors.DTO;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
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
