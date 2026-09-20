package com.myportfolio.hospitalreservation.Doctors.DTO;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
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
