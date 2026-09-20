package com.myportfolio.hospitalreservation.reservation.admin.service;

import com.myportfolio.hospitalreservation.reservation.admin.repository.ReservationAdminRepository;
import com.myportfolio.hospitalreservation.reservation.domain.ReservationStatus;
import com.myportfolio.hospitalreservation.reservation.domain.Reservations;
import com.myportfolio.hospitalreservation.reservation.admin.exception.InvalidReservationStatusException;
import com.myportfolio.hospitalreservation.reservation.exception.ReservationNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReservationAdminService {
    private final ReservationAdminRepository reservationAdminRepository;
    @Transactional
    public void completeReservation(Long reservationId){
        Reservations reservation =
                reservationAdminRepository.findById(reservationId)
                        .orElseThrow(ReservationNotFoundException::new);

        if (reservation.getStatus() != ReservationStatus.RESERVED) {
            throw new InvalidReservationStatusException();
        }

        reservation.setStatus(ReservationStatus.COMPLETED);

    }


}
