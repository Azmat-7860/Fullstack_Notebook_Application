package com.ak;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class NotebookBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotebookBackendApplication.class, args);
	}
	/*
	 * tommorow's plan response error as JSON making all service class with react
	 * adding spring security and jwt
	 */
	@Bean
	public PasswordEncoder passEncoder() {
		return new BCryptPasswordEncoder();
	}

}
