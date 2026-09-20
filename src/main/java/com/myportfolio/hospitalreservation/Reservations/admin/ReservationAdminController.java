package com.myportfolio.hospitalreservation.Reservations.admin;

import com.myportfolio.hospitalreservation.Reservations.ReservationRepository;
import com.myportfolio.hospitalreservation.Reservations.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/reservations")
public class ReservationAdminController {
    private final ReservationAdminService reservationAdminService;

    @PatchMapping("/{reservationId}/complete")
    public void completeReservation(
            @PathVariable Long reservationId
    ) {
        reservationAdminService.completeReservation(reservationId);
    }
}
