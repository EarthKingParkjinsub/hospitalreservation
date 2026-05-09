package com.myportfolio.hospitalreservation.Doctors;

import com.myportfolio.hospitalreservation.Reservations.ReservationService;
import com.myportfolio.hospitalreservation.Reservations.ReservationStatus;
import com.myportfolio.hospitalreservation.Reservations.Reservations;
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
    List<Doctors> doctors(@PathVariable Long departmentId){
        return doctorsService.findAllDoctor(departmentId);


    }
    @GetMapping("/api/doctors/detail/{doctorId}")
    String doctorDetailPage(@PathVariable Long doctorId, Model model){

        var doctor = doctorsService.findDoctorById(doctorId);
        model.addAttribute("doctor",doctor.get());


        return "detail.html";




    }


}
