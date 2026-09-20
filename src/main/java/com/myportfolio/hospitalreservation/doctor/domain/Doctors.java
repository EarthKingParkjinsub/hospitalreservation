package com.myportfolio.hospitalreservation.doctor.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(
        name = "doctor",
        schema = "hospitalreservation"
)
@ToString
@Getter
@Setter
public class Doctors {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Long departmentsId;
    private String department; //중복발생
    private String specialty;
    private String description;
    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private DoctorsStatus status;


}
