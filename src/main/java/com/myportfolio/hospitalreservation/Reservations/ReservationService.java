package com.myportfolio.hospitalreservation.Reservations;
import com.myportfolio.hospitalreservation.Doctors.Doctors;
import com.myportfolio.hospitalreservation.Doctors.DoctorsController;
import com.myportfolio.hospitalreservation.Doctors.DoctorsRepository;
import com.myportfolio.hospitalreservation.Doctors.DoctorsStatus;
import com.myportfolio.hospitalreservation.Doctors.exceptions.DoctorNotFoundApiException;
import com.myportfolio.hospitalreservation.Doctors.exceptions.DoctorNotFoundException;
import com.myportfolio.hospitalreservation.Members.CustomUser;
import com.myportfolio.hospitalreservation.Members.DTO.MyPageViewDTO;
import com.myportfolio.hospitalreservation.Members.MemberRepository;
import com.myportfolio.hospitalreservation.Members.Members;
import com.myportfolio.hospitalreservation.Reservations.DTO.ChangeReservationPageDTO;
import com.myportfolio.hospitalreservation.Reservations.DTO.MyPageReservationDTO;
import com.myportfolio.hospitalreservation.Reservations.DTO.ReservationSuccessDTO;
import com.myportfolio.hospitalreservation.Reservations.DTO.reservationUsedInDetailPageDTO;
import com.myportfolio.hospitalreservation.Reservations.admin.exceptions.InvalidReservationStatusException;
import com.myportfolio.hospitalreservation.Reservations.exceptions.*;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.InvalidVaccineReservationStatusException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final DoctorsRepository doctorsRepository;
    private final MemberRepository memberRepository;
    private static final List<LocalTime> RESERVATION_TIMES = List.of(
            LocalTime.of(9, 0),
            LocalTime.of(10, 0),
            LocalTime.of(11, 0),
            LocalTime.of(13, 0),
            LocalTime.of(14, 0),
            LocalTime.of(15, 0),
            LocalTime.of(16, 0)
    );

    @Transactional
    public void changeReservation(
            Long reservationId,
            LocalDate newDate,
            LocalTime newTime,
            Authentication auth
    ) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        Reservations reservation = reservationRepository.findById(reservationId)
                .orElseThrow(ReservationNotFoundException::new);

        if (!reservation.getMember().getId().equals(user.getMemberId())) {
            throw new UnauthorizedReservationAccessException();
        }

        if (reservation.getStatus() != ReservationStatus.RESERVED) {
            throw new InvalidVaccineReservationStatusException();
        }

        if (newDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("오늘 이전 날짜로는 변경할 수 없습니다.");
        }

        if (newDate.equals(LocalDate.now()) && newTime.isBefore(LocalTime.now())) {
            throw new IllegalArgumentException("이미 지난 시간으로는 변경할 수 없습니다.");
        }

        if (!RESERVATION_TIMES.contains(newTime)) {
            throw new InvalidReservationTimeException();
        }



        reservation.setReservationDate(newDate);
        reservation.setReservationTime(newTime);

        try {
            reservationRepository.saveAndFlush(reservation);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateReservationException();
        }
    }

    @Transactional(readOnly = true)
    public ChangeReservationPageDTO getChangeReservationPageData(
            Long reservationId,
            LocalDate selectedDate,
            Authentication auth
    ) {
        CustomUser user = (CustomUser) auth.getPrincipal();

        Reservations reservation = reservationRepository.findById(reservationId)
                .orElseThrow(ReservationNotFoundException::new);

        Doctors doctor = reservation.getDoctor();

        if (!reservation.getMember().getId().equals(user.getMemberId())) {
            throw new UnauthorizedReservationAccessException();
        }

        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new IllegalStateException("취소된 예약은 변경할 수 없습니다.");
        }

        LocalDate date = selectedDate != null
                ? selectedDate
                : reservation.getReservationDate();




        List<Reservations> reservedReservations =
                reservationRepository.findByDoctor_IdAndReservationDate(
                        doctor.getId(),
                        date
                ); //멀티컬럼인덱스추가

        List<LocalTime> reservedTimes = reservedReservations.stream()
                .filter(r -> r.getStatus() == ReservationStatus.RESERVED)
                .filter(r -> !r.getId().equals(reservationId))
                .map(Reservations::getReservationTime)
                .toList();

        List<LocalTime> allTimes = List.of(
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(13, 0),
                LocalTime.of(14, 0),
                LocalTime.of(15, 0),
                LocalTime.of(16, 0)
        );

        return new ChangeReservationPageDTO(
                reservation.getId(),
                reservation.getReservationDate(),
                reservation.getReservationTime(),
                doctor.getId(),
                doctor.getName(),
                date,
                allTimes,
                reservedTimes
        );
    }


    public List<reservationUsedInDetailPageDTO> getReservedTime(Long id,LocalDate date){
        if (!doctorsRepository.existsById(id)) {
            throw new DoctorNotFoundApiException();
        }
        var result = reservationRepository.findByDoctor_IdAndReservationDate(id,date); //%


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return result.stream()
                .map(reservation ->{
                    String time = reservation.getReservationTime().format(formatter);
                    String status = reservation.getStatus().name();
                    var new_dto = new reservationUsedInDetailPageDTO();
                    new_dto.setReservationTime(time);
                    new_dto.setStatus(status);

                    return new_dto;


                })
                .toList();
    }
    @Transactional
    public Long createReservation(Map<String, String> data, Authentication auth){

        Long doctorId = Long.parseLong(data.get("doctorId"));
        LocalDate reservationDate = LocalDate.parse(data.get("reservationDate"));
        LocalTime reservationTime = LocalTime.parse(data.get("reservationTime"));
        var user = (CustomUser) auth.getPrincipal();

        Doctors getDoctor = doctorsRepository.findByIdWithPessimistic(doctorId)
                .orElseThrow(DoctorNotFoundApiException::new);

        if (reservationDate.isBefore(LocalDate.now())) {
            throw new InvalidReservationScheduleException();
        }

        if (reservationDate.equals(LocalDate.now())
                && reservationTime.isBefore(LocalTime.now())) {
            throw new InvalidReservationScheduleException();
        }

        if (!RESERVATION_TIMES.contains(reservationTime)) {
            throw new InvalidReservationTimeException();
        }



        if(getDoctor.getStatus() != DoctorsStatus.AVAILABLE){

            throw new DoctorUnavailableException();
        }


        var new_reservation = new Reservations();
        Members members = memberRepository.getReferenceById(user.getMemberId());


        new_reservation.setReservationDate(reservationDate);
        new_reservation.setReservationTime(reservationTime);
        new_reservation.setDoctor(getDoctor);
        new_reservation.setMember(members);
        new_reservation.setStatus(ReservationStatus.RESERVED);
        try {
            Reservations saved = reservationRepository.saveAndFlush(new_reservation);
            return saved.getId();
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateReservationException();
        }


    }
    public ReservationSuccessDTO findReservationById(Long reservationId, Authentication auth) {

        CustomUser user = (CustomUser) auth.getPrincipal();

        Reservations reservation = reservationRepository.findById(reservationId)
                .orElseThrow(ReservationNotFoundException::new);

        Long loginUserId = user.getMemberId();
        Long reservationOwnerId = reservation.getMember().getId();

        if (!loginUserId.equals(reservationOwnerId)) {
            throw new UnauthorizedReservationAccessException();
        }

        return new ReservationSuccessDTO(reservation);
    }

    public List<MyPageReservationDTO> getMyReservation(Authentication auth , LocalDate date){
        CustomUser user = (CustomUser) auth.getPrincipal();
        List<Reservations> result = reservationRepository.findByMember_IdAndReservationDate(user.getMemberId(),date);
        return result.stream()
                .map(reservation -> {
                    MyPageReservationDTO dto = new MyPageReservationDTO();

                    dto.setReservationId(reservation.getId());
                    dto.setDoctorName(reservation.getDoctor().getName());
                    dto.setDepartment(reservation.getDoctor().getDepartment());
                    dto.setDisplayName(user.getName());
                    dto.setReservationDate(reservation.getReservationDate().toString());
                    dto.setReservationTime(reservation.getReservationTime().toString());
                    dto.setStatus(reservation.getStatus().name());

                    return dto;
                })
                .toList();


    }

    public MyPageViewDTO getMyPageData(Authentication auth, LocalDate date) {

        if (date == null) {
            date = LocalDate.now();
        }

        List<MyPageReservationDTO> reservations =
                getMyReservation(auth, date);

        return new MyPageViewDTO(date, reservations);
    }

    @Transactional(isolation=Isolation.READ_COMMITTED)
    public void cancelReservation(Long reservationId, Authentication auth) {

        CustomUser user = (CustomUser) auth.getPrincipal();

        Reservations reservation = reservationRepository.findById(reservationId)
                .orElseThrow(ReservationNotFoundException::new);

        if (!reservation.getMember().getId().equals(user.getMemberId())) {
            throw new UnauthorizedReservationAccessException();
        }

        if (reservation.getStatus() != ReservationStatus.RESERVED) {
            throw new InvalidReservationStatusException();
        }

        reservation.setStatus(ReservationStatus.CANCELLED);
    }



}
