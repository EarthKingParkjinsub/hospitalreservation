package com.myportfolio.hospitalreservation.vaccine.reservation.repository;

import com.myportfolio.hospitalreservation.vaccine.reservation.domain.VaccineReservation;
import com.myportfolio.hospitalreservation.vaccine.schedule.domain.VaccineSchedule;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface VaccineReservationRepository extends JpaRepository<VaccineReservation, Long> {

    List<VaccineReservation> findByMember_IdAndVaccineSchedule_VaccinationDateOrderByVaccineSchedule_VaccinationDateAsc(
            Long memberId,
            LocalDate vaccinationDate
    );

    @Modifying
    @Query("""
    update VaccineReservation r
    set r.status = 'CANCELLED'
    where r.id = :reservationId
    and r.member.id = :memberId
    and r.status = 'RESERVED'
""")
    int cancelIfReservedByMember(Long reservationId, Long memberId);






}
