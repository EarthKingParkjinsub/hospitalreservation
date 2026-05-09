package com.myportfolio.hospitalreservation.Reservations;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservations,Long> {
    List<Reservations> findByDoctor_IdAndReservationDate(Long doctorId,LocalDate date);
}
