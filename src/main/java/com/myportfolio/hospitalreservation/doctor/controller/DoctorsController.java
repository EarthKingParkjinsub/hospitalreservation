package com.myportfolio.hospitalreservation.doctor.controller;

import com.myportfolio.hospitalreservation.doctor.dto.DoctorSearchResponseDTO;
import com.myportfolio.hospitalreservation.doctor.service.DoctorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DoctorsController {
    private final DoctorsService doctorsService;

    @GetMapping("/")
    String mainPage() {
        return "main.html";
    }

    @GetMapping("/doctors/detail/{doctorId}")
    String doctorDetailPage(@PathVariable Long doctorId, Model model) {
        var doctor = doctorsService.findDoctorById(doctorId);
        model.addAttribute("doctor", doctor);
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
