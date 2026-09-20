package com.myportfolio.hospitalreservation.reservation.admin.repository;

import com.myportfolio.hospitalreservation.reservation.domain.Reservations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface ReservationAdminRepository extends JpaRepository<Reservations,Long> {
    @Modifying
    @Query(
            value = """
        UPDATE hospitalreservation.reservation
        SET status = 'NO_SHOW'
        WHERE status = 'RESERVED'
          AND (reservation_date + reservation_time)
              < NOW() - INTERVAL '30 minutes'
    """,
            nativeQuery = true
    )
    int markNoShowReservations(); //status , date , time 인덱스
}
