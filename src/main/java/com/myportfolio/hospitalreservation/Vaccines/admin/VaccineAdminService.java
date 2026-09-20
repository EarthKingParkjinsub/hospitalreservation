package com.myportfolio.hospitalreservation.Vaccines.admin;

import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservation;
import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservationRepository;
import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservationStatus;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.InvalidVaccineReservationStatusException;
import com.myportfolio.hospitalreservation.Vaccines.exceptions.VaccineReservationNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VaccineAdminService {

    private final VaccineReservationRepository vaccineReservationRepository;


    // CHECKED_IN → COMPLETED
    @Transactional
    public void complete(Long reservationId) {

        VaccineReservation reservation =
                vaccineReservationRepository.findById(reservationId)
                        .orElseThrow(VaccineReservationNotFoundException::new);

        if (reservation.getStatus()
                != VaccineReservationStatus.RESERVED) {

            throw new InvalidVaccineReservationStatusException();
        }

        reservation.setStatus(
                VaccineReservationStatus.COMPLETED
        );
    }


    // RESERVED → NO_SHOW
    @Transactional
    public void noShow(Long reservationId) {

        VaccineReservation reservation =
                vaccineReservationRepository.findById(reservationId)
                        .orElseThrow(VaccineReservationNotFoundException::new);

        if (reservation.getStatus()
                != VaccineReservationStatus.RESERVED) {

            throw new InvalidVaccineReservationStatusException();
        }

        reservation.setStatus(
                VaccineReservationStatus.NO_SHOW
        );
    }
}