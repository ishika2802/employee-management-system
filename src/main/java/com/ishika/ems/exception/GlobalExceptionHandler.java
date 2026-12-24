package com.ishika.ems.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleNotFound(
			EmployeeNotFoundException ex){
		Map<String, String> error = new HashMap<String, String>();
		
		error.put("error", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(DuplicateEmailException.class)
	public ResponseEntity<Map<String, String>> handleDuplicateEmail(
			DuplicateEmailException ex){
		
		Map<String, String> error = new HashMap<String, String>();
		error.put("error", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}
	
	public ResponseEntity<Map<String, String>> handleValidation(
			MethodArgumentNotValidException ex){
		Map<String, String> error = new HashMap<String, String>();
		
		ex.getBindingResult().getFieldErrors().forEach(
				fieldError -> error.put(fieldError.getField(), fieldError.getDefaultMessage())
		);
		
		return ResponseEntity.badRequest().body(error);
	}
	
}
