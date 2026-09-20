package com.myportfolio.hospitalreservation.reservation.admin.controller;

import com.myportfolio.hospitalreservation.reservation.admin.service.ReservationAdminService;
import com.myportfolio.hospitalreservation.reservation.domain.ReservationStatus;
import com.myportfolio.hospitalreservation.reservation.dto.ReservationStatusUpdateRequestDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/reservations")
public class ReservationAdminController {

    private final ReservationAdminService reservationAdminService;

    @PatchMapping("/{reservationId}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long reservationId,
            @RequestBody ReservationStatusUpdateRequestDTO request
    ) {
        if (request.getStatus() != ReservationStatus.COMPLETED) {
            throw new IllegalArgumentException("status는 COMPLETED만 허용됩니다.");
        }

        reservationAdminService.completeReservation(reservationId);
        return ResponseEntity.noContent().build();
    }
}
