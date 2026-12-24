package com.ishika.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.ishika.ems.dto.EmployeeRequest;
import com.ishika.ems.dto.EmployeeResponse;

public interface EmployeeService {

	EmployeeResponse createEmployee(EmployeeRequest employeeRequest);
	
	EmployeeResponse getEmployeeId(Long id);
	
//	List<EmployeeResponse> getAllEmployeesDetails();
	
	EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest);
	
	void deleteEmployee(Long id);
	
	Page<EmployeeResponse> getAllEmployees(
			int page, 
			int size,
			String sortBy,
			String direction
	);
	
	Page<EmployeeResponse> searchEmployees(
			String firstName,
			String lastName,
			String department,
			Boolean active,
			int page,
			int size,
			String sortBy,
			String direction
	);
}
