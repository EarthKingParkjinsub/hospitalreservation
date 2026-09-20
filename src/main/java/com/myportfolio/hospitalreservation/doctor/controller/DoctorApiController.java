package com.myportfolio.hospitalreservation.doctor.controller;

import com.myportfolio.hospitalreservation.doctor.dto.DoctorDetailResponseDTO;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorListResponseDTO;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorSearchResponseDTO;
import com.myportfolio.hospitalreservation.doctor.service.DoctorsService;
import com.myportfolio.hospitalreservation.reservation.dto.reservationUsedInDetailPageDTO;
import com.myportfolio.hospitalreservation.reservation.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DoctorApiController {

    private final DoctorsService doctorsService;
    private final ReservationService reservationService;

    @GetMapping("/departments/{departmentId}/doctors")
    public List<DoctorListResponseDTO> getDoctorsByDepartment(
            @PathVariable Long departmentId
    ) {
        return doctorsService.findAllDoctor(departmentId);
    }

    @GetMapping("/doctors/{doctorId}")
    public DoctorDetailResponseDTO getDoctor(
            @PathVariable Long doctorId
    ) {
        return doctorsService.findDoctorById(doctorId);
    }

    @GetMapping("/doctors")
    public List<DoctorSearchResponseDTO> searchDoctors(
            @RequestParam String keyword
    ) {
        return doctorsService.searchDoctorsByName(keyword);
    }

    @GetMapping("/doctors/{doctorId}/reservation-slots")
    public List<reservationUsedInDetailPageDTO> getReservationSlots(
            @PathVariable Long doctorId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return reservationService.getReservedTime(doctorId, date);
    }
}
