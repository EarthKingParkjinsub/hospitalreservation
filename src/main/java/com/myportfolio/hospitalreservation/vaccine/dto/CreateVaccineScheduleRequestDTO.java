package com.myportfolio.hospitalreservation.vaccine.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class CreateVaccineScheduleRequestDTO {
    private Long vaccineId;
    private Long stock;
    private Long capacity;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate date;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime time;
}
