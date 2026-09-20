package com.myportfolio.hospitalreservation.doctor.dto;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import lombok.Getter;

@Getter
public class DoctorDetailResponseDTO {

    private Long id;
    private String name;
    private String department;
    private String specialty;
    private String description;
    private String imageUrl;

    public DoctorDetailResponseDTO(Doctors doctor) {
        this.id = doctor.getId();
        this.name = doctor.getName();

        // Doctors 엔티티에 department가 String으로 있으면 이거 사용
        this.department = doctor.getDepartment();

        this.specialty = doctor.getSpecialty();
        this.description = doctor.getDescription();
        this.imageUrl = doctor.getImageUrl();
    }
}
