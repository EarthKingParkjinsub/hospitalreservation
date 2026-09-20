package com.myportfolio.hospitalreservation.member.repository;

import com.myportfolio.hospitalreservation.member.domain.Members;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Members,Long> {
    boolean existsByUsername(String username);
    Optional<Members> findByUsername(String username);

}
