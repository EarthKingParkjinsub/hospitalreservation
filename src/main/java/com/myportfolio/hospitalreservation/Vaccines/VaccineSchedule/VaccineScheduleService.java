package com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule;

import com.myportfolio.hospitalreservation.Vaccines.Vaccine.VaccineRepository;
import com.myportfolio.hospitalreservation.Vaccines.Vaccine.Vaccines;
import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.exceptions.InvalidVaccineScheduleException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccineScheduleService {
    private final VaccineScheduleRepository vaccineScheduleRepository;
    private final VaccineRepository vaccineRepository;

    @Transactional(readOnly = true)
    public List<VaccineSchedule> getVaccineSchedule(Long vaccineId) {
        return vaccineScheduleRepository.findSchedules(
                vaccineId,
                LocalDate.now()
        );//(vaccineId,vaccineDate) 멀티컬럼인덱스만들기
    }
    @Transactional
    public void VaccineRegister(Long vaccineId, Long stock, LocalDate date, LocalTime time, Long capacity){
        Vaccines vaccine  = vaccineRepository.getReferenceById(vaccineId);

        LocalDateTime vaccinationDateTime =
                LocalDateTime.of(date, time);

        if (vaccinationDateTime.isBefore(LocalDateTime.now())) {
            throw new InvalidVaccineScheduleException();
        }

        if (stock < 0 || capacity <= 0) {
            throw new IllegalArgumentException();
        }

        var vaccineSchedule = new VaccineSchedule();


        vaccineSchedule.setVaccine(vaccine);
        vaccineSchedule.setStock(stock);
        vaccineSchedule.setVaccinationDate(date);
        vaccineSchedule.setCapacity(capacity);
        vaccineSchedule.setRemainingCapacity(capacity);

        vaccineScheduleRepository.save(vaccineSchedule);

    }
}
