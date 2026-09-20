package com.myportfolio.hospitalreservation.reservation.dto;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import com.myportfolio.hospitalreservation.reservation.domain.Reservations;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Getter
@AllArgsConstructor
public class ChangeReservationPageDTO {
    private Long reservationId;
    private LocalDate reservationDate;
    private LocalTime reservationTime;

    private Long doctorId;
    private String doctorName;

    private LocalDate selectedDate;
    private List<LocalTime> allTimes;
    private List<LocalTime> reservedTimes;
}