package com.myportfolio.hospitalreservation.doctor.service;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import com.myportfolio.hospitalreservation.doctor.repository.DoctorsRepository;
import com.myportfolio.hospitalreservation.department.repository.DepartmentsRepository;
import com.myportfolio.hospitalreservation.department.exception.DepartmentNotFoundException;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorDetailResponseDTO;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorListResponseDTO;
import com.myportfolio.hospitalreservation.doctor.dto.DoctorSearchResponseDTO;
import com.myportfolio.hospitalreservation.doctor.exception.DoctorNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class DoctorsService {
    private final DoctorsRepository doctorsRepository;
    private final DepartmentsRepository departmentsRepository;

    public List<DoctorListResponseDTO> findAllDoctor(Long departmentId){
        if (!departmentsRepository.existsById(departmentId)) {
            throw new DepartmentNotFoundException();
        }
        return doctorsRepository.findByDepartmentsId(departmentId)
                .stream()
                .map(DoctorListResponseDTO::new)
                .toList();

       //캐싱 + 나중에 의사수가 엄청 많아지면 인덱스

    }
    public DoctorDetailResponseDTO findDoctorById(Long doctorId) {
        Doctors doctor = doctorsRepository.findById(doctorId)
                .orElseThrow(DoctorNotFoundException::new);

        return new DoctorDetailResponseDTO(doctor);
    } //캐싱

    public List<DoctorSearchResponseDTO> searchDoctorsByName(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        return doctorsRepository.findByNameContaining(keyword.trim())
                .stream()
                .map(DoctorSearchResponseDTO::new)
                .toList();
        //풀텍스트인덱스
    }
}
