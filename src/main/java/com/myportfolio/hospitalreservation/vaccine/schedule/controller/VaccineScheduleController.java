package com.myportfolio.hospitalreservation.vaccine.schedule.controller;

import com.myportfolio.hospitalreservation.vaccine.repository.VaccineRepository;
import com.myportfolio.hospitalreservation.vaccine.schedule.service.VaccineScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/admin/vaccine")
@RequiredArgsConstructor
public class VaccineScheduleController {
    private final VaccineScheduleService vaccineScheduleService;
    private final VaccineRepository vaccineRepository;

    @PostMapping("/VaccineRegister")
    public String register(
            @RequestParam Long vaccineId,
            @RequestParam Long stock,
            @RequestParam Long capacity,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime time
    ) {
        vaccineScheduleService.VaccineRegister(vaccineId, stock, date, time, capacity);
        return "redirect:/vaccines";
    }

    @GetMapping("/VaccineRegisterPage")
    public String registerPage(Model model) {
        model.addAttribute("vaccines", vaccineRepository.findAll());
        return "vaccineRegisterPage.html";
    }
}
