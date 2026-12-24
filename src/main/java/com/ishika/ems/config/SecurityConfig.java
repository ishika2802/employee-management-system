package com.ishika.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ishika.ems.security.JwtAuthenticationFilter;
import com.ishika.ems.service.CustomUserDetailsService;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class SecurityConfig {


	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final CustomUserDetailsService customUserDetailsService;
	private final PasswordEncoder passwordEncoder;
	
	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
			CustomUserDetailsService customUserDetailsService,
			PasswordEncoder passwordEncoder) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
		this.customUserDetailsService = customUserDetailsService;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(customUserDetailsService);
		
		provider.setPasswordEncoder(passwordEncoder);
		
		return provider;
	}
	
	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration configuration) throws Exception{
		return configuration.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) 
			throws Exception {
		
		httpSecurity.csrf(csrf -> csrf.disable())
		.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.exceptionHandling(exception -> exception
			    .authenticationEntryPoint((request, response, authException) ->
			        response.sendError(
			            HttpServletResponse.SC_UNAUTHORIZED,
			            "Unauthorized"
			        )
			    )
			)
		.authenticationProvider(authenticationProvider())
		.authorizeHttpRequests(auth -> auth
			    .requestMatchers("/api/auth/**").permitAll()
			    .requestMatchers(
			        "/swagger-ui/**",
			        "/swagger-ui.html",
			        "/v3/api-docs/**"
			    ).permitAll()
			    .requestMatchers("/actuator/health").permitAll()
			    .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")
			    .requestMatchers("/api/employees/**").hasAnyRole("ADMIN", "USER")
			    .anyRequest().authenticated()
			)
			.addFilterBefore(
			    jwtAuthenticationFilter,
			    UsernamePasswordAuthenticationFilter.class
			);
		
		return httpSecurity.build();
		
	}
	
	
}
