package com.ishika.ems.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ishika.ems.entity.User;
import com.ishika.ems.repository.UserRepository;

@Configuration
public class AdminAccountInitializer {
	
	@Bean
	CommandLineRunner createAdmin(
			UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			@Value("${app.admin.username:}") String username,
			@Value("${app.admin.email:}") String email,
			@Value("${app.admin.password:}") String password) {
		
		return args -> {
			if(username.isBlank() || email.isBlank() || password.isBlank()) {
				System.out.println("Admin setup skipped: credentials are not configured");
				return;
			}
			
			if(userRepository.existsByUsername(username) || 
				userRepository.existsByEmail(email)) {
				System.out.println("Admin Account already exists. Skipping setup");
				return;
			}
			
			User admin = new User();
			admin.setUsername(username);
			admin.setEmail(email);
			admin.setPassword(passwordEncoder.encode(password));
			admin.setRole("ADMIN");
			
			userRepository.save(admin);
			
			System.out.println("Admin account created successfully");
		};
	}
}
