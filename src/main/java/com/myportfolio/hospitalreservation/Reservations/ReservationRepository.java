package com.myportfolio.hospitalreservation.Reservations;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservations,Long> {
    List<Reservations> findByDoctor_IdAndReservationDate(Long doctorId,LocalDate date);
    List<Reservations> findByMember_IdAndReservationDate(
            Long memberId,
            LocalDate reservationDate
    );


}
