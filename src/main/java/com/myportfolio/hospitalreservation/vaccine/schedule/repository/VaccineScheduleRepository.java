package com.myportfolio.hospitalreservation.vaccine.schedule.repository;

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

public interface VaccineScheduleRepository extends JpaRepository<VaccineSchedule, Long> {

    List<VaccineSchedule> findByVaccinationDateGreaterThanEqualOrderByVaccinationDateAsc(LocalDate date);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select vs from VaccineSchedule vs where vs.id = :scheduleId")
    Optional<VaccineSchedule> findByIdWithPessimisticLock(@Param("scheduleId") Long scheduleId);

    @Modifying
    @Query("""
    update VaccineSchedule s
    set s.stock = s.stock + 1
    where s.id = :scheduleId
    """)
    int increaseStock(Long scheduleId);

    @Modifying
    @Query("""
        update VaccineSchedule v
        set v.remainingCapacity = v.remainingCapacity + 1
        where v.id = :scheduleId
          and v.remainingCapacity < v.capacity
    """)
    int increaseRemainingCapacity(
            @Param("scheduleId") Long scheduleId
    );

    @Modifying
    @Query("""
    update VaccineSchedule v
    set v.stock = v.stock - 1
    where v.id = :scheduleId
    and v.stock > 0
    """)
    int decreaseStock(Long scheduleId);

    @Modifying
    @Query("""
        update VaccineSchedule v
        set v.remainingCapacity = v.remainingCapacity - 1
        where v.id = :scheduleId
          and v.remainingCapacity > 0
    """)
    int decreaseRemainingCapacity(
            @Param("scheduleId") Long scheduleId
    );

    @Query("""
    select v
    from VaccineSchedule v
    where v.vaccine.id = :vaccineId
      and v.vaccinationDate >= :today
    order by v.vaccinationDate asc
    """)
    List<VaccineSchedule> findSchedules(
            @Param("vaccineId") Long vaccineId,
            @Param("today") LocalDate today
    );
}
