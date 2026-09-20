package com.myportfolio.hospitalreservation.vaccine.admin.repository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface VaccineAdminRepository {

    @Modifying
    @Query(
            value = """
            UPDATE hospitalreservation.vaccine_reservation vr
            SET status = 'NO_SHOW'
            FROM hospitalreservation.vaccine_schedule vs
            WHERE vr.vaccine_schedule_id = vs.id
              AND vr.status = 'RESERVED'
              AND (vs.vaccination_date + vs.vaccination_time) < :cutoff
        """,
            nativeQuery = true
    )
    int markExpiredReservationsAsNoShow(
            @Param("cutoff") LocalDateTime cutoff
    ); // status,date,time
}
