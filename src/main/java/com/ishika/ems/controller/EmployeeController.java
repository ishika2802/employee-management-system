package com.ishika.ems.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ishika.ems.dto.EmployeeRequest;
import com.ishika.ems.dto.EmployeeResponse;
import com.ishika.ems.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee Management", description = "APIS's for managing employee records")
public class EmployeeController {

	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@Operation(
			summary = "Create Employee",
			description = "Creates a new employee record")
	@ApiResponses({
		@ApiResponse(responseCode = "201", description = "Employee created successfully"),
		@ApiResponse(responseCode = "400", description = "Invalid employee details"),
        @ApiResponse(responseCode = "401", description = "Authentication required"),
        @ApiResponse(responseCode = "409", description = "Employee email already exists")
	})
	@PostMapping
	public ResponseEntity<EmployeeResponse> createEmployee(
			@Valid @RequestBody EmployeeRequest employeeRequest){
		EmployeeResponse employeeResponse = employeeService.createEmployee(employeeRequest);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(employeeResponse);
	}
	
//	@GetMapping
//	public ResponseEntity<List<EmployeeResponse>> getAllEmployeesDetails(){
//		return ResponseEntity.ok(employeeService.getAllEmployeesDetails());
//	}
	@Operation(
	        summary = "Get employee by ID",
	        description = "Retrieves an employee using their unique employee ID."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "200", description = "Employee retrieved successfully"),
	        @ApiResponse(responseCode = "401", description = "Authentication required"),
	        @ApiResponse(responseCode = "404", description = "Employee not found")
	   })
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponse> getEmployeeById(
			@PathVariable Long id){
		return ResponseEntity.ok(employeeService.getEmployeeId(id));
	}
	
	@Operation(
	        summary = "Update employee",
	        description = "Updates the details of an existing employee."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "200", description = "Employee updated successfully"),
	        @ApiResponse(responseCode = "400", description = "Invalid employee details"),
	        @ApiResponse(responseCode = "401", description = "Authentication required"),
	        @ApiResponse(responseCode = "404", description = "Employee not found"),
	        @ApiResponse(responseCode = "409", description = "Employee email already exists")
	    })
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponse> updateEmployee(
			@PathVariable Long id,
			@Valid @RequestBody EmployeeRequest employeeRequest){
		return ResponseEntity.ok(employeeService.updateEmployee(id, employeeRequest));
	}
	
	@Operation(
	        summary = "Delete employee",
	        description = "Deletes an employee record. Requires ADMIN role."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "204", description = "Employee deleted successfully"),
	        @ApiResponse(responseCode = "401", description = "Authentication required"),
	        @ApiResponse(responseCode = "403", description = "ADMIN role required"),
	        @ApiResponse(responseCode = "404", description = "Employee not found")
	    })
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
		employeeService.deleteEmployee(id);
		
		return ResponseEntity.noContent().build();
	}
	
	@Operation(
	        summary = "Get all employees",
	        description = "Retrieves employees using pagination and sorting."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "200", description = "Employees retrieved successfully"),
	        @ApiResponse(responseCode = "401", description = "Authentication required")
	    })
	@GetMapping
	public ResponseEntity<Page<EmployeeResponse>> getAllEmployees(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "asc") String direction){
		
		return ResponseEntity.ok(employeeService.getAllEmployees(
				page,
				size,
				sortBy,
				direction));
	}
	
	@Operation(
	        summary = "Search employees",
	        description = "Searches employees using first name, last name, department and active status, with pagination and sorting."
	    )
	    @ApiResponses({
	        @ApiResponse(responseCode = "200", description = "Search completed successfully"),
	        @ApiResponse(responseCode = "401", description = "Authentication required")
	    })
	@GetMapping("/search")
	public ResponseEntity<Page<EmployeeResponse>> searchEmployees(

        @RequestParam(required = false) String firstName,
        @RequestParam(required = false) String lastName,
        @RequestParam(required = false) String department,
        @RequestParam(required = false) Boolean active,

        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    return ResponseEntity.ok(
            employeeService.searchEmployees(
                    firstName, lastName, department, active,
                    page, size, sortBy, direction
            )
    );
}

	
}
