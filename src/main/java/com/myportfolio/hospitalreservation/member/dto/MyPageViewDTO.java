package com.myportfolio.hospitalreservation.member.dto;

import com.myportfolio.hospitalreservation.reservation.dto.MyPageReservationDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
@AllArgsConstructor
public class MyPageViewDTO {

    private LocalDate selectedDate;
    private List<MyPageReservationDTO> reservations;
}