package com.myportfolio.hospitalreservation.Vaccines.VaccineReservation;

import com.myportfolio.hospitalreservation.Members.CustomUser;
import com.myportfolio.hospitalreservation.Members.MemberRepository;
import com.myportfolio.hospitalreservation.Members.Members;
import com.myportfolio.hospitalreservation.Vaccines.DTO.MyPageVaccineReservationDTO;
import com.myportfolio.hospitalreservation.Vaccines.DTO.VaccineListDTO;
import com.myportfolio.hospitalreservation.Vaccines.DTO.VaccineReservationSuccessDTO;
import com.myportfolio.hospitalreservation.Vaccines.DTO.VaccineScheduleDTO;
import com.myportfolio.hospitalreservation.Vaccines.Vaccine.VaccineRepository;
import com.myportfolio.hospitalreservation.Vaccines.Vaccine.Vaccines;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.VaccineSchedule;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.VaccineScheduleRepository;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.InvalidVaccineReservationStatusException;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.InvalidVaccineScheduleException;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.VaccineCancellationDeadlineException;
import com.myportfolio.hospitalreservation.Vaccines.exceptions.*;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.ErrorResponseException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VaccineReservationService {

    private final VaccineRepository vaccineRepository;
    private final VaccineScheduleRepository vaccineScheduleRepository;
    private final VaccineReservationRepository vaccineReservationRepository;
    private final MemberRepository memberRepository;






    @Transactional(readOnly = true)
    public List<VaccineListDTO> getVaccineReservationPageData() {
        List<Vaccines> vaccines = vaccineRepository.findAll(); //페이징
        List<VaccineSchedule> schedules = vaccineScheduleRepository
                .findByVaccinationDateGreaterThanEqualOrderByVaccinationDateAsc(LocalDate.now()); //인덱스 만들기

        Map<Long, List<VaccineScheduleDTO>> scheduleMap = schedules.stream()
                .collect(Collectors.groupingBy(
                        schedule -> schedule.getVaccine().getId(),
                        Collectors.mapping(VaccineScheduleDTO::new, Collectors.toList())
                ));

        return vaccines.stream()
                .map(vaccine -> new VaccineListDTO(
                        vaccine,
                        scheduleMap.getOrDefault(vaccine.getId(), List.of())
                ))
                .toList();
    }

    @Transactional
    public Long reserveVaccine(
            Long scheduleId,
            Authentication auth
    ) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        // 1. 스케줄 존재 확인
        VaccineSchedule vaccineSchedule =
                vaccineScheduleRepository.findById(scheduleId)
                        .orElseThrow(VaccineScheduleNotFoundException::new);

        // 2. 과거 일정인지 확인
        LocalDateTime vaccinationDateTime =
                LocalDateTime.of(
                        vaccineSchedule.getVaccinationDate(),
                        vaccineSchedule.getVaccinationTime()
                );

        if (vaccinationDateTime.isBefore(LocalDateTime.now())) {
            throw new InvalidVaccineScheduleException();
        }

        // 3. 시간대 자리 확보
        int updatedRemainingCapacity =
                vaccineScheduleRepository
                        .decreaseRemainingCapacity(scheduleId);

        if (updatedRemainingCapacity == 0) {
            throw new InvalidVaccineScheduleException();
        }

        // 4. 백신 재고 확보
        int updatedStock =
                vaccineScheduleRepository.decreaseStock(scheduleId);

        if (updatedStock == 0) {
            throw new OutOfVaccineStockException();
        }

        // 5. 예약 생성
        Members member =
                memberRepository.getReferenceById(user.getMemberId());

        VaccineReservation vaccineReservation =
                new VaccineReservation();

        vaccineReservation.setMember(member);
        vaccineReservation.setVaccineSchedule(vaccineSchedule);
        vaccineReservation.setStatus(
                VaccineReservationStatus.RESERVED
        );

        // 클라이언트가 보낸 시간이 아니라 스케줄의 시간을 사용
        vaccineReservation.setReservationTime(
                vaccineSchedule.getVaccinationTime()
        );

        try {
            VaccineReservation saved =
                    vaccineReservationRepository
                            .saveAndFlush(vaccineReservation);

            return saved.getId();

        } catch (DataIntegrityViolationException e) {
            throw new AlreadyReservedVaccineException();
        }
    }

    @Transactional(readOnly = true)
    public VaccineReservationSuccessDTO findVaccineReservationById(Long reservationId, Authentication auth) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        VaccineReservation reservation = vaccineReservationRepository.findById(reservationId)
                .orElseThrow(VaccineReservationNotFoundException::new);



        if (!reservation.getMember().getId().equals(user.getMemberId())) {
            throw new UnauthorizedVaccineReservationAccessException();
        }

        return new VaccineReservationSuccessDTO(reservation);
    }

    @Transactional(readOnly = true)
    public List<MyPageVaccineReservationDTO> getMyVaccineReservation(Authentication auth, LocalDate date) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        return vaccineReservationRepository
                .findByMember_IdAndVaccineSchedule_VaccinationDateOrderByVaccineSchedule_VaccinationDateAsc(
                        user.getMemberId(),
                        date
                )
                .stream()
                .map(MyPageVaccineReservationDTO::new)
                .toList();
    }

    @Transactional
    public void cancelVaccineReservation(Long reservationId, Authentication auth) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        VaccineReservation reservation = vaccineReservationRepository
                .findById(reservationId)
                .orElseThrow(VaccineReservationNotFoundException::new);

        Long scheduleId = reservation.getVaccineSchedule().getId();

        if (!reservation.getMember().getId().equals(user.getMemberId())) {
            throw new UnauthorizedVaccineReservationAccessException();
        }

        if (reservation.getStatus() != VaccineReservationStatus.RESERVED) {
            throw new InvalidVaccineReservationStatusException();
        }

        LocalDateTime vaccinationDateTime =
                LocalDateTime.of(
                        reservation.getVaccineSchedule().getVaccinationDate(),
                        reservation.getVaccineSchedule().getVaccinationTime()
                );

        if (LocalDateTime.now().isAfter(vaccinationDateTime.minusHours(2))) {
            throw new VaccineCancellationDeadlineException();
        }

        int updated = vaccineReservationRepository.cancelIfReservedByMember(
                reservationId,
                user.getMemberId()
        );

        if (updated == 0) {
            throw new InvalidVaccineReservationStatusException();
        }


        vaccineScheduleRepository.increaseRemainingCapacity(scheduleId);

        vaccineScheduleRepository.increaseStock(scheduleId);
    }
}
