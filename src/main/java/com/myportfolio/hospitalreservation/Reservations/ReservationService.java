package com.myportfolio.hospitalreservation.Reservations;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
import com.myportfolio.hospitalreservation.Doctors.DoctorsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
@RequiredArgsConstructor
@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final DoctorsRepository doctorsRepository;
    public List<Reservations> findReservationByIdAndReservationDate(Long id,LocalDate date){

        return reservationRepository.findByDoctor_IdAndReservationDate(id,date);
    }

    public Long createReservation(Long id, LocalDate date, LocalTime time){

        var new_reservation = new Reservations();
        Doctors doctor = doctorsRepository.getReferenceById(id);
        new_reservation.setReservationDate(date);
        new_reservation.setReservationTime(time);
        new_reservation.setDoctor(doctor);
        new_reservation.setStatus(ReservationStatus.RESERVED);
        Reservations savedReservation = reservationRepository.save(new_reservation);

        return savedReservation.getId();


    }
    public Reservations findReservationById(Long reservationId){
        return reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("예약 정보를 찾을 수 없습니다."));
    }
}
