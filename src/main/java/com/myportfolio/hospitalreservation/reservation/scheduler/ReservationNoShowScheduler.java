package com.myportfolio.hospitalreservation.reservation.scheduler;

import com.myportfolio.hospitalreservation.reservation.admin.repository.ReservationAdminRepository;
import com.myportfolio.hospitalreservation.reservation.admin.service.ReservationAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class ReservationNoShowScheduler {

    private final ReservationAdminService reservationAdminService;
    private final ReservationAdminRepository reservationAdminRepository;

    // 1분마다 실행
    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void markNoShow() {
        reservationAdminRepository.markNoShowReservations();
    }
}
