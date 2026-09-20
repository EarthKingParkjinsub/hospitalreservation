package com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule;

import com.myportfolio.hospitalreservation.Vaccines.Vaccine.Vaccines;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(
        name = "vaccine_schedule",
        schema = "hospitalreservation",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "unique_vaccine_date",
                        columnNames = {"vaccine_id", "vaccination_date"}
                )
        }
)
public class VaccineSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vaccine_id", nullable = false)
    private Vaccines vaccine;

    @Column(name = "vaccination_date", nullable = false)
    private LocalDate vaccinationDate;

    @Column(name = "vaccination_time", nullable = false)
    private LocalTime vaccinationTime;

    // 해당 시간대에 예약 가능한 최대 인원
    @Column(nullable = false)
    private Long capacity;

    @Column(nullable = false)
    private Long remainingCapacity;

    @Column(nullable = false)
    private Long stock;
}
