package com.myportfolio.hospitalreservation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class HospitalreservationApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalreservationApplication.class, args);
	}

}
