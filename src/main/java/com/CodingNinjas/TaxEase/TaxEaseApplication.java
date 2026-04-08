package com.CodingNinjas.TaxEase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity  // Enables method-level security
public class TaxEaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaxEaseApplication.class, args);
	}

}
