package com.myportfolio.hospitalreservation.Vaccines.admin;

import com.myportfolio.hospitalreservation.Vaccines.VaccineReservation.VaccineReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class VaccineNoShowScheduler {

    private final VaccineAdminRepository vaccineAdminRepository;
    // 1분마다 확인
    @Scheduled(fixedDelay = 60000)
    @Transactional
    public void markNoShow() {

        LocalDateTime cutoff =
                LocalDateTime.now().minusMinutes(30);

        vaccineAdminRepository.markExpiredReservationsAsNoShow(cutoff);
    }
}