package com.myportfolio.hospitalreservation.Reservations.DTO;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
import com.myportfolio.hospitalreservation.Reservations.Reservations;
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