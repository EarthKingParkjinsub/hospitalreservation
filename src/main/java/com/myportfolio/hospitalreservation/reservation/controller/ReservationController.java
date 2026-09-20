package com.myportfolio.hospitalreservation.reservation.controller;

import com.myportfolio.hospitalreservation.member.dto.MyPageViewDTO;
import com.myportfolio.hospitalreservation.reservation.service.ReservationService;
import com.myportfolio.hospitalreservation.vaccine.dto.MyPageVaccineReservationDTO;
import com.myportfolio.hospitalreservation.vaccine.reservation.service.VaccineReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    private final VaccineReservationService vaccineReservationService;

    @GetMapping("/reservation/success/{reservationId}")
    String reservationSuccess(
            @PathVariable Long reservationId,
            Authentication auth,
            Model model
    ) {
        var result = reservationService.findReservationById(reservationId, auth);
        model.addAttribute("reservation", result);
        return "reservationSuccess.html";
    }

    @GetMapping("/myPage")
    public String myPage(
            Authentication auth,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Model model
    ) {
        MyPageViewDTO myPageData = reservationService.getMyPageData(auth, date);
        List<MyPageVaccineReservationDTO> vaccineReservations =
                vaccineReservationService.getMyVaccineReservation(auth, myPageData.getSelectedDate());

        model.addAttribute("selectedDate", myPageData.getSelectedDate());
        model.addAttribute("reservations", myPageData.getReservations());
        model.addAttribute("vaccineReservations", vaccineReservations);

        return "myPage.html";
    }

    @PatchMapping("/myPage/reservations/{reservationId}/cancel")
    public String cancelReservationFromMyPage(
            @PathVariable Long reservationId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Authentication auth
    ) {
        reservationService.cancelReservation(reservationId, auth);
        return "redirect:/myPage?date=" + date;
    }

    @PatchMapping("/myPage/reservations/{reservationId}/change")
    public String changeReservation(
            @PathVariable Long reservationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate reservationDate,
            @RequestParam @DateTimeFormat(pattern = "HH:mm") LocalTime reservationTime,
            Authentication auth
    ) {
        reservationService.changeReservation(
                reservationId,
                reservationDate,
                reservationTime,
                auth
        );

        return "redirect:/myPage?date=" + reservationDate;
    }
}
