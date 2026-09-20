package com.myportfolio.hospitalreservation.vaccine.reservation.domain;

import com.myportfolio.hospitalreservation.member.domain.Members;
import com.myportfolio.hospitalreservation.vaccine.schedule.domain.VaccineSchedule;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(
        name = "vaccine_reservation",
        schema = "hospitalreservation"
)
public class VaccineReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Members member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vaccine_schedule_id", nullable = false)
    private VaccineSchedule vaccineSchedule;

    @Column(name = "reservation_time", nullable = false)
    private LocalTime reservationTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VaccineReservationStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();

        if (this.status == null) {
            this.status = VaccineReservationStatus.RESERVED;
        }
    }
}
