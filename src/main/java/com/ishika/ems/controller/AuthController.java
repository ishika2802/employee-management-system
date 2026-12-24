package com.ishika.ems.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishika.ems.dto.auth.AuthResponse;
import com.ishika.ems.dto.auth.LoginRequest;
import com.ishika.ems.dto.auth.RegisterRequest;
import com.ishika.ems.service.AuthService;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/api/auth")
@SecurityRequirements
public class AuthController {

	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		this.authService = authService;
	}
	
	@Operation(
			summary = "Register a new user",
			description = "Creates a new user account with the USER role")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "User registered successfully"),
		@ApiResponse(responseCode = "400", description = "Invalid registration details"),
		@ApiResponse(responseCode = "409", description = "Username or email alrady exists")
	})
	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest registerRequest){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(authService.register(registerRequest));
	}
	
	@Operation(
			summary = "User login",
			description = "Authenticates a user and returns a JWT Bearer token")
	@ApiResponses({
		@ApiResponse(responseCode = "200", description = "Login successful"),
		@ApiResponse(responseCode = "401", description = "Invalid username or password")
	})
	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(
			@Valid @RequestBody LoginRequest loginRequest){
		return ResponseEntity.ok(authService.login(loginRequest));
	}
	
	
}
