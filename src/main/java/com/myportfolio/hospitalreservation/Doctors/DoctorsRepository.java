package com.myportfolio.hospitalreservation.Doctors;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorsRepository extends JpaRepository<Doctors,Long> {
    List<Doctors> findByDepartmentsId(Long departmentId);
}
