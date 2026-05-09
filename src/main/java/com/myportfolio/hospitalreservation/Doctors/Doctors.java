package com.myportfolio.hospitalreservation.Doctors;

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
    private Integer departmentsId;
    private String department;
    private String specialty;
    private String description;
    private String imageUrl;


}
