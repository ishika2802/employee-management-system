package com.ishika.ems.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ishika.ems.dto.auth.AuthResponse;
import com.ishika.ems.dto.auth.LoginRequest;
import com.ishika.ems.dto.auth.RegisterRequest;
import com.ishika.ems.entity.User;
import com.ishika.ems.repository.UserRepository;
import com.ishika.ems.security.JwtService;

@Service
public class AuthService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	
	public AuthService(UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			AuthenticationManager authenticationManager,
			JwtService jwtService) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
	}
	
	public String register(RegisterRequest registerRequest) {
		if(userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already exists");
        }
		
		if(userRepository.existsByEmail(registerRequest.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already exists");
		}
		
		User user = new User();
		user.setUsername(registerRequest.getUsername());
		user.setEmail(registerRequest.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
		user.setRole("USER");
		
		userRepository.save(user);
		
		return "User registered success";
	}

	public AuthResponse login(LoginRequest request) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		
		String token = jwtService.generateToken((org.springframework.security.core.userdetails.UserDetails)
                authentication.getPrincipal());
		
		User user = userRepository.findByUsername(request.getUsername())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
		
		return new AuthResponse(token, 
				user.getUsername(), 
				user.getRole());
	}
}
