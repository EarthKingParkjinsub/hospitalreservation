package com.myportfolio.hospitalreservation.Reservations;

import com.myportfolio.hospitalreservation.Reservations.DTO.reservationUsedInDetailPageDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ReservationController {
    private final ReservationService reservationService;
    @GetMapping("/api/doctors/detail/{doctorId}/available-times")
    @ResponseBody
    List<reservationUsedInDetailPageDTO> getAvailableTimes(@PathVariable Long doctorId,
                                         @RequestParam LocalDate date){

        var result= reservationService.findReservationByIdAndReservationDate(doctorId,date);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return result.stream()
                .map(reservation ->{
                    String time = reservation.getReservationTime().format(formatter);
                    String status = reservation.getStatus().name();
                    var new_dto = new reservationUsedInDetailPageDTO();
                    new_dto.setReservationTime(time);
                    new_dto.setStatus(status);

                    return new_dto;


                })
                .toList();



    }

    @GetMapping("/reservation/success/{reservationId}")
    String reservationSuccess(@PathVariable Long reservationId, Model model){
        var result = reservationService.findReservationById(reservationId);
        model.addAttribute("reservation",result);

        return "reservationSuccess.html";


    }


    @PostMapping("/api/create_reservation")
    @ResponseBody
    Map<String, Object> createReservation(@RequestBody Map<String, String> data){
        Long doctorId = Long.parseLong(data.get("doctorId"));
        LocalDate reservationDate = LocalDate.parse(data.get("reservationDate"));
        LocalTime reservationTime = LocalTime.parse(data.get("reservationTime"));
        Long reservationId=reservationService.createReservation(doctorId,reservationDate,reservationTime);

        return Map.of(
                "message", "예약 완료",
                "reservationId", reservationId
        );


    }
}
