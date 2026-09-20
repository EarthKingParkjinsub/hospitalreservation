package com.myportfolio.hospitalreservation.vaccine.controller;

import com.myportfolio.hospitalreservation.vaccine.dto.VaccineListDTO;
import com.myportfolio.hospitalreservation.vaccine.dto.VaccineReservationSuccessDTO;
import com.myportfolio.hospitalreservation.vaccine.reservation.service.VaccineReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class VaccineController {

    private final VaccineReservationService vaccineReservationService;

    @GetMapping("/vaccines")
    public String vaccinePage(Model model) {
        List<VaccineListDTO> vaccines = vaccineReservationService.getVaccineReservationPageData();
        model.addAttribute("vaccines", vaccines);
        return "vaccine.html";
    }

    @PostMapping("/vaccines/schedules/{scheduleId}/reserve")
    public String reserveVaccine(
            @PathVariable Long scheduleId,
            LocalTime localTime,
            Authentication auth
    ) {
        Long reservationId = vaccineReservationService.reserveVaccine(scheduleId,auth);
        return "redirect:/vaccines/reservation/success/" + reservationId;
    }

    @GetMapping("/vaccines/reservation/success/{reservationId}")
    public String vaccineReservationSuccess(
            @PathVariable Long reservationId,
            Authentication auth,
            Model model
    ) {
        VaccineReservationSuccessDTO reservation = vaccineReservationService
                .findVaccineReservationById(reservationId, auth);

        model.addAttribute("reservation", reservation);
        return "vaccineReservationSuccess.html";
    }

    @PatchMapping("/myPage/vaccine-reservations/{reservationId}/cancel")
    public String cancelVaccineReservationFromMyPage(
            @PathVariable Long reservationId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            Authentication auth
    ) {
        vaccineReservationService.cancelVaccineReservation(reservationId, auth);
        return "redirect:/myPage?date=" + date;
    }
}
