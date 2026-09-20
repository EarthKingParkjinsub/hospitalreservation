//package com.myportfolio.hospitalreservation.Vaccines;
//
//import com.myportfolio.hospitalreservation.Vaccines.Vaccine.VaccineRepository;
//import com.myportfolio.hospitalreservation.Vaccines.Vaccine.Vaccines;
//import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.VaccineSchedule;
//import com.myportfolio.hospitalreservation.Vaccines.VaccineSchedule.VaccineScheduleRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//
//@Component
//@Order(2)
//@RequiredArgsConstructor
//public class VaccineDataInitializer implements CommandLineRunner {
//
//    private final VaccineRepository vaccineRepository;
//    private final VaccineScheduleRepository vaccineScheduleRepository;
//
//    @Override
//    @Transactional
//    public void run(String... args) {
//        if (vaccineRepository.count() > 0) {
//            return;
//        }
//
//        Vaccines flu = new Vaccines();
//        flu.setName("독감 백신");
//        flu.setDescription("인플루엔자 예방을 위한 계절성 예방접종입니다.");
//        flu.setPrice(30000);
//        vaccineRepository.save(flu);
//
//        Vaccines hepatitisB = new Vaccines();
//        hepatitisB.setName("B형간염 백신");
//        hepatitisB.setDescription("B형간염 예방을 위한 예방접종입니다.");
//        hepatitisB.setPrice(25000);
//        vaccineRepository.save(hepatitisB);
//
//        LocalDate startDate = LocalDate.now().plusDays(1);
//
//        createSchedule(flu, startDate, 10L);
//        createSchedule(flu, startDate.plusDays(1), 5L);
//        createSchedule(flu, startDate.plusDays(2), 1L);
//        createSchedule(flu, startDate.plusDays(3), 0L);
//        createSchedule(flu, startDate.plusDays(4), 8L);
//
//        createSchedule(hepatitisB, startDate, 3L);
//        createSchedule(hepatitisB, startDate.plusDays(2), 2L);
//        createSchedule(hepatitisB, startDate.plusDays(4), 0L);
//    }
//
//    private void createSchedule(Vaccines vaccine, LocalDate date, Long stock) {
//        VaccineSchedule schedule = new VaccineSchedule();
//        schedule.setVaccine(vaccine);
//        schedule.setVaccinationDate(date);
//        schedule.setStock(stock);
//        vaccineScheduleRepository.save(schedule);
//    }
//}
