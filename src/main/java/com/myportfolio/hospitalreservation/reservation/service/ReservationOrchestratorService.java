package com.myportfolio.hospitalreservation.reservation.service;

import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationOrchestratorService {
    private final ReservationService reservationService;

    public void cancelReservationWithRetry(Long reservationId, Authentication auth){
        while(true){
            try{
                reservationService.cancelReservation(reservationId,auth);
                return;

            }catch (ObjectOptimisticLockingFailureException e){
                System.out.println(e.toString());
            }
        }

    }
}
