package com.example.transcational_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class TranscationalManagementApplication {

	public static void main(String[] args) {
		SpringApplication.run(TranscationalManagementApplication.class, args);
	}

}
