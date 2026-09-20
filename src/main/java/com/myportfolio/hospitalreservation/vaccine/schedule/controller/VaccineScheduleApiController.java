package com.myportfolio.hospitalreservation.vaccine.schedule.controller;

import com.myportfolio.hospitalreservation.vaccine.dto.CreateVaccineScheduleRequestDTO;
import com.myportfolio.hospitalreservation.vaccine.schedule.service.VaccineScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/vaccine-schedules")
@RequiredArgsConstructor
public class VaccineScheduleApiController {

    private final VaccineScheduleService vaccineScheduleService;

    @PostMapping
    public ResponseEntity<Void> createSchedule(
            @RequestBody CreateVaccineScheduleRequestDTO request
    ) {
        if (request.getVaccineId() == null
                || request.getStock() == null
                || request.getCapacity() == null
                || request.getDate() == null
                || request.getTime() == null) {
            throw new IllegalArgumentException("vaccineId, stock, capacity, date, time은 필수입니다.");
        }

        vaccineScheduleService.VaccineRegister(
                request.getVaccineId(),
                request.getStock(),
                request.getDate(),
                request.getTime(),
                request.getCapacity()
        );
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
