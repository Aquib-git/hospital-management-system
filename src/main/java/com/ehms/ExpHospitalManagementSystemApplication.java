package com.ehms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Express Hospital Management System (EHMS).
 * <p>
 * Early-stage Spring Boot + Thymeleaf application backed by an Oracle database.
 */
@SpringBootApplication
public class ExpHospitalManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExpHospitalManagementSystemApplication.class, args);
	}

}
