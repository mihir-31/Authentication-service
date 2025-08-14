package com.space.journalApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class JournalApplication {

	public static void main(String[] args) {
		SpringApplication.run(JournalApplication.class, args);
		System.out.println("Journal App with Role-Based Access Control is running!");
		System.out.println("Access the application at: http://localhost:8080");
		System.out.println("H2 Console at: http://localhost:8080/h2-console");
	}
}
