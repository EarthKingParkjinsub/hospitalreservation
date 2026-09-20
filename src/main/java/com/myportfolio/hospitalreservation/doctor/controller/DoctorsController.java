package com.myportfolio.hospitalreservation.doctor.controller;

import com.myportfolio.hospitalreservation.doctor.service.DoctorsService;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorListResponseDTO;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorSearchResponseDTO;
import com.myportfolio.hospitalreservation.reservation.service.ReservationService;
import com.myportfolio.hospitalreservation.reservation.domain.ReservationStatus;
import com.myportfolio.hospitalreservation.reservation.domain.Reservations;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class DoctorsController {
    private final DoctorsService doctorsService;
    private final ReservationService reservationService;
    @GetMapping("/")
    String mainPage(){
        return "main.html";

    }

    @GetMapping("/api/departments/{departmentId}/doctors")
    @ResponseBody
    List<DoctorListResponseDTO> doctors(@PathVariable Long departmentId){
        return doctorsService.findAllDoctor(departmentId);


    }
    @GetMapping("/doctors/detail/{doctorId}")
    String doctorDetailPage(@PathVariable Long doctorId, Model model){

        var doctor = doctorsService.findDoctorById(doctorId);
        model.addAttribute("doctor",doctor);


        return "detail.html";




    }

    @GetMapping("/doctors/search")
    public String searchDoctors(
            @RequestParam String keyword,
            Model model
    ) {
        List<DoctorSearchResponseDTO> doctors =
                doctorsService.searchDoctorsByName(keyword);

        model.addAttribute("keyword", keyword);
        model.addAttribute("doctors", doctors);

        return "doctorSearch.html";
    }


}
