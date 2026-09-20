package com.myportfolio.hospitalreservation.reservation.controller;

import com.myportfolio.hospitalreservation.reservation.service.ReservationOrchestratorService;
import com.myportfolio.hospitalreservation.reservation.service.ReservationService;
import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import com.myportfolio.hospitalreservation.member.dto.MyPageViewDTO;
import com.myportfolio.hospitalreservation.reservation.dto.ChangeReservationPageDTO;
import com.myportfolio.hospitalreservation.reservation.dto.MyPageReservationDTO;
import com.myportfolio.hospitalreservation.reservation.dto.reservationUsedInDetailPageDTO;
import com.myportfolio.hospitalreservation.vaccine.reservation.service.VaccineReservationService;
import com.myportfolio.hospitalreservation.vaccine.dto.MyPageVaccineReservationDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    private final ReservationOrchestratorService reservationOrchestratorService;
    private final VaccineReservationService vaccineReservationService;
    @GetMapping("/api/doctors/detail/{doctorId}/available-times")
    @ResponseBody
    List<reservationUsedInDetailPageDTO> getAvailableTimes(@PathVariable Long doctorId,
                                                           @RequestParam LocalDate date){


        return reservationService.getReservedTime(doctorId,date);



    }

    @GetMapping("/myPage/reservations/{reservationId}/change")
    @ResponseBody
    public ChangeReservationPageDTO changeReservationPage(
            @PathVariable Long reservationId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Authentication auth,
            Model model
    ) {
        ChangeReservationPageDTO result =
                reservationService.getChangeReservationPageData(reservationId, date, auth);

//        model.addAttribute("reservation", result.getReservation());
//        model.addAttribute("doctor", result.getDoctor());
//        model.addAttribute("selectedDate", result.getSelectedDate());
//        model.addAttribute("allTimes", result.getAllTimes());
//        model.addAttribute("reservedTimes", result.getReservedTimes());
//
//        return "changeReservationPage.html";
        return result;
    }

    @GetMapping("/reservation/success/{reservationId}")
    String reservationSuccess(@PathVariable Long reservationId,Authentication auth, Model model){


        var result = reservationService.findReservationById(reservationId,auth);
        model.addAttribute("reservation",result);

        return "reservationSuccess.html";


    }

    @GetMapping("/api/getMyReservation")
    @ResponseBody
    List<MyPageReservationDTO> myPage(
            Authentication auth,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        return reservationService.getMyReservation(auth,date);
    }

    @GetMapping("/myPage")
    public String myPage(
            Authentication auth,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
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


    @PostMapping("/api/create_reservation")
    @ResponseBody
    Map<String, Object> createReservation(@RequestBody Map<String, String> data, Authentication auth){

        Long reservationId=reservationService.createReservation(data,auth);

        return Map.of(
                "message", "예약 완료",
                "reservationId", reservationId
        );


    }

    @PatchMapping("/myPage/reservations/{reservationId}/cancel")
    public String cancelReservationFromMyPage(
            @PathVariable Long reservationId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            Authentication auth
    ) {
//        reservationOrchestratorService.cancelReservationWithRetry(reservationId, auth);
        reservationService.cancelReservation(reservationId,auth);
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
