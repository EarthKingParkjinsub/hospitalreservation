package com.myportfolio.hospitalreservation.reservation.controller;

import com.myportfolio.hospitalreservation.reservation.domain.ReservationStatus;
import com.myportfolio.hospitalreservation.reservation.dto.ChangeReservationPageDTO;
import com.myportfolio.hospitalreservation.reservation.dto.ChangeReservationRequestDTO;
import com.myportfolio.hospitalreservation.reservation.dto.MyPageReservationDTO;
import com.myportfolio.hospitalreservation.reservation.dto.ReservationStatusUpdateRequestDTO;
import com.myportfolio.hospitalreservation.reservation.dto.ReservationSuccessDTO;
import com.myportfolio.hospitalreservation.reservation.service.ReservationService;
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
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationApiController {

    private final ReservationService reservationService;

    @GetMapping
    public List<MyPageReservationDTO> getMyReservations(
            Authentication auth,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return reservationService.getMyReservation(auth, date);
    }

    @GetMapping("/{reservationId}")
    public ReservationSuccessDTO getReservation(
            @PathVariable Long reservationId,
            Authentication auth
    ) {
        return reservationService.findReservationById(reservationId, auth);
    }

    @GetMapping("/{reservationId}/change-options")
    public ChangeReservationPageDTO getChangeOptions(
            @PathVariable Long reservationId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            Authentication auth
    ) {
        return reservationService.getChangeReservationPageData(reservationId, date, auth);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createReservation(
            @RequestBody Map<String, String> data,
            Authentication auth
    ) {
        Long reservationId = reservationService.createReservation(data, auth);
        URI location = URI.create("/api/reservations/" + reservationId);

        return ResponseEntity
                .created(location)
                .body(Map.of(
                        "message", "예약 완료",
                        "reservationId", reservationId
                ));
    }

    @PatchMapping("/{reservationId}")
    public ResponseEntity<Void> changeReservation(
            @PathVariable Long reservationId,
            @RequestBody ChangeReservationRequestDTO request,
            Authentication auth
    ) {
        if (request.getReservationDate() == null || request.getReservationTime() == null) {
            throw new IllegalArgumentException("reservationDate와 reservationTime은 필수입니다.");
        }

        reservationService.changeReservation(
                reservationId,
                request.getReservationDate(),
                request.getReservationTime(),
                auth
        );
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{reservationId}/status")
    public ResponseEntity<Void> updateReservationStatus(
            @PathVariable Long reservationId,
            @RequestBody ReservationStatusUpdateRequestDTO request,
            Authentication auth
    ) {
        if (request.getStatus() != ReservationStatus.CANCELLED) {
            throw new IllegalArgumentException("status는 CANCELLED만 허용됩니다.");
        }

        reservationService.cancelReservation(reservationId, auth);
        return ResponseEntity.noContent().build();
    }
}
