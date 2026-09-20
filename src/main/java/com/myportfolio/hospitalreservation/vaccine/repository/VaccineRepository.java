package com.myportfolio.hospitalreservation.vaccine.repository;

import com.myportfolio.hospitalreservation.vaccine.domain.Vaccines;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VaccineRepository extends JpaRepository<Vaccines, Long> {
}
