package com.myportfolio.hospitalreservation.department.repository;

import com.myportfolio.hospitalreservation.department.domain.Departments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentsRepository extends JpaRepository<Departments,Long> {
}
