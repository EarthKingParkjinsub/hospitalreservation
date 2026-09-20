//package com.myportfolio.hospitalreservation.Vaccines;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.core.annotation.Order;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.stereotype.Component;
//
//@Component
//@Order(1)
//@RequiredArgsConstructor
//public class VaccineIndexInitializer implements CommandLineRunner {
//
//    private final JdbcTemplate jdbcTemplate;
//
//    @Override
//    public void run(String... args) {
//        jdbcTemplate.execute("""
//            CREATE UNIQUE INDEX IF NOT EXISTS unique_active_vaccine_reservation
//            ON hospitalreservation.vaccine_reservation (member_id, vaccine_schedule_id)
//            WHERE status = 'RESERVED'
//        """);
//    }
//}
