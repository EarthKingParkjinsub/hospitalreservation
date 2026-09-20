package com.myportfolio.hospitalreservation.doctor.repository;

import com.myportfolio.hospitalreservation.doctor.domain.Doctors;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DoctorsRepository extends JpaRepository<Doctors,Long> {
    List<Doctors> findByDepartmentsId(Long departmentId);
    List<Doctors> findByNameContaining(String keyword);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select d from Doctors d where d.id = :id")
    Optional<Doctors> findByIdWithPessimistic(@Param("id") Long id);
}
