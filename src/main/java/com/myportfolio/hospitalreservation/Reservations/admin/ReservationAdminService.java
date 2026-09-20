package com.myportfolio.hospitalreservation.Reservations.admin;

import com.myportfolio.hospitalreservation.Reservations.ReservationStatus;
import com.myportfolio.hospitalreservation.Reservations.Reservations;
import com.myportfolio.hospitalreservation.Reservations.admin.exceptions.InvalidReservationStatusException;
import com.myportfolio.hospitalreservation.Reservations.exceptions.ReservationNotFoundException;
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
