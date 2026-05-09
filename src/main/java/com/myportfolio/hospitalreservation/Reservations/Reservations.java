package com.myportfolio.hospitalreservation.Reservations;

import com.myportfolio.hospitalreservation.Doctors.Doctors;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(
        name = "reservation",
        schema = "hospitalreservation",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_doctor_date_time",
                        columnNames = {"doctor_id", "reservation_date", "reservation_time"}
                )
        }
)
public class Reservations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 예약은 의사 1명에게 속함
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctors doctor;

    @Column(name = "reservation_date", nullable = false)
    private LocalDate reservationDate;

    @Column(name = "reservation_time", nullable = false)
    private LocalTime reservationTime;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

    @PrePersist //기존에 있던 객체를 수정하는 거 말고 새 객체가 insert되기 전에 밑에 있는 코드 실행해주세요
    public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }
}