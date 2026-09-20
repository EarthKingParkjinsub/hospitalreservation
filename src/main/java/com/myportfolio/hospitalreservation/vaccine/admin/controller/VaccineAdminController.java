package com.myportfolio.hospitalreservation.vaccine.admin.controller;

import com.myportfolio.hospitalreservation.vaccine.admin.service.VaccineAdminService;
import com.myportfolio.hospitalreservation.vaccine.dto.VaccineReservationStatusUpdateRequestDTO;
import com.myportfolio.hospitalreservation.vaccine.reservation.domain.VaccineReservationStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/vaccine-reservations")
@RequiredArgsConstructor
public class VaccineAdminController {

    private final VaccineAdminService vaccineAdminService;

    @PatchMapping("/{reservationId}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long reservationId,
            @RequestBody VaccineReservationStatusUpdateRequestDTO request
    ) {
        if (request.getStatus() == VaccineReservationStatus.COMPLETED) {
            vaccineAdminService.complete(reservationId);
            return ResponseEntity.noContent().build();
        }

        if (request.getStatus() == VaccineReservationStatus.NO_SHOW) {
            vaccineAdminService.noShow(reservationId);
            return ResponseEntity.noContent().build();
        }

        throw new IllegalArgumentException("status는 COMPLETED 또는 NO_SHOW만 허용됩니다.");
    }
}
