package com.myportfolio.hospitalreservation.vaccine.service;

import com.myportfolio.hospitalreservation.vaccine.domain.Vaccines;
import com.myportfolio.hospitalreservation.vaccine.repository.VaccineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VaccineService {
    private final VaccineRepository vaccineRepository;

    @Transactional(readOnly = true)
    public List<Vaccines> getVaccines(){
        return vaccineRepository.findAll();
    }


}
