package com.myportfolio.hospitalreservation.vaccine.controller;

import com.myportfolio.hospitalreservation.vaccine.dto.MyPageVaccineReservationDTO;
import com.myportfolio.hospitalreservation.vaccine.dto.VaccineListDTO;
import com.myportfolio.hospitalreservation.vaccine.dto.VaccineReservationStatusUpdateRequestDTO;
import com.myportfolio.hospitalreservation.vaccine.dto.VaccineReservationSuccessDTO;
import com.myportfolio.hospitalreservation.vaccine.reservation.domain.VaccineReservationStatus;
import com.myportfolio.hospitalreservation.vaccine.reservation.service.VaccineReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VaccineApiController {

    private final VaccineReservationService vaccineReservationService;

    @GetMapping("/vaccines")
    public List<VaccineListDTO> getVaccines() {
        return vaccineReservationService.getVaccineReservationPageData();
    }

    @GetMapping("/vaccine-reservations")
    public List<MyPageVaccineReservationDTO> getMyVaccineReservations(
            Authentication auth,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return vaccineReservationService.getMyVaccineReservation(auth, date);
    }

    @PostMapping("/vaccine-schedules/{scheduleId}/reservations")
    public ResponseEntity<Map<String, Object>> createVaccineReservation(
            @PathVariable Long scheduleId,
            Authentication auth
    ) {
        Long reservationId = vaccineReservationService.reserveVaccine(scheduleId, auth);
        URI location = URI.create("/api/vaccine-reservations/" + reservationId);

        return ResponseEntity
                .created(location)
                .body(Map.of(
                        "message", "백신 예약 완료",
                        "reservationId", reservationId
                ));
    }

    @GetMapping("/vaccine-reservations/{reservationId}")
    public VaccineReservationSuccessDTO getVaccineReservation(
            @PathVariable Long reservationId,
            Authentication auth
    ) {
        return vaccineReservationService.findVaccineReservationById(reservationId, auth);
    }

    @PatchMapping("/vaccine-reservations/{reservationId}/status")
    public ResponseEntity<Void> updateVaccineReservationStatus(
            @PathVariable Long reservationId,
            @RequestBody VaccineReservationStatusUpdateRequestDTO request,
            Authentication auth
    ) {
        if (request.getStatus() != VaccineReservationStatus.CANCELLED) {
            throw new IllegalArgumentException("status는 CANCELLED만 허용됩니다.");
        }

        vaccineReservationService.cancelVaccineReservation(reservationId, auth);
        return ResponseEntity.noContent().build();
    }
}
