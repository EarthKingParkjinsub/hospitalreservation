package com.myportfolio.hospitalreservation.Doctors;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class DoctorsService {
    private final DoctorsRepository doctorsRepository;

    public List<Doctors> findAllDoctor(Long id){
        return doctorsRepository.findByDepartmentsId(id);



    }
    public Optional<Doctors> findDoctorById(Long id){
        return doctorsRepository.findById(id);
    }
}
