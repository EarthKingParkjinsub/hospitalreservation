package com.myportfolio.hospitalreservation.Members;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Members,Long> {
    boolean existsByUsername(String username);
    Optional<Members> findByUsername(String username);

}
