package com.myportfolio.hospitalreservation.Members.DTO;

import com.myportfolio.hospitalreservation.Reservations.DTO.MyPageReservationDTO;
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