package com.ishika.ems.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ishika.ems.dto.EmployeeRequest;
import com.ishika.ems.dto.EmployeeResponse;
import com.ishika.ems.entity.Employee;
import com.ishika.ems.exception.DuplicateEmailException;
import com.ishika.ems.exception.EmployeeNotFoundException;
import com.ishika.ems.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {
	
	@Mock
	private EmployeeRepository employeeRepository;

	@InjectMocks
	private EmployeeServiceImpl employeeServiceImpl;
	
	private EmployeeRequest employeeRequest;
	private Employee employee;
	
	@BeforeEach
	void setUp() {
		employeeRequest = new EmployeeRequest();
		employeeRequest.setFirstName("Ishika");
		employeeRequest.setLastName("Patel");
		employeeRequest.setEmail("ip512@test.com");
		employeeRequest.setDepartment("Engineering");
		employeeRequest.setDesignation("Senior Software Engineer");
		employeeRequest.setSalary(new BigDecimal("65000.00"));
		employeeRequest.setJoiningDate(LocalDate.of(2025, 10, 26));
		
		employee = new Employee();
		employee.setId(1L);
		employee.setFirstName("Ishika");
        employee.setLastName("Patel");
        employee.setEmail("ip512@test.com");
        employee.setDepartment("Engineering");
        employee.setDesignation("Senior Software Engineer");
        employee.setSalary(new BigDecimal("65000.00"));
        employee.setJoiningDate(LocalDate.of(2025, 10, 26));
        employee.setActive(true);
		
	}
	
	@Test
	void createEmployee_shouldReturnEmployeeResponse() {
		when(employeeRepository.existsByEmail(employeeRequest.getEmail()))
		.thenReturn(false);
		
		when(employeeRepository.save(any(Employee.class)))
		.thenReturn(employee);
		
		EmployeeResponse employeeResponse = employeeServiceImpl.createEmployee(employeeRequest);
		
		assertNotNull(employeeResponse);
		assertEquals("Ishika", employeeResponse.getFirstName());
		assertEquals("Patel", employeeResponse.getLastName());
		assertEquals("ip512@test.com", employeeResponse.getEmail());
		
		verify(employeeRepository).save(any(Employee.class));
		
	}
	
	@Test
	void createEmployee_shouldThrowExceptionWhenEmailAlreadyExists() {
		when(employeeRepository.existsByEmail(employeeRequest.getEmail()))
		.thenReturn(true);
		
		assertThrows(DuplicateEmailException.class, 
				() -> employeeServiceImpl.createEmployee(employeeRequest));
		
		verify(employeeRepository, never()).save(any(Employee.class));
	}
	
	@Test
	void getEmployeeById_shouldReturnEmployeeResponse() {
		when(employeeRepository.findById(1L))
		.thenReturn(Optional.of(employee));
		
		EmployeeResponse employeeResponse = employeeServiceImpl.getEmployeeId(1L);
		
		assertNotNull(employeeResponse);
		assertEquals(1L, employeeResponse.getId());
		assertEquals("Ishika", employeeResponse.getFirstName());
	}
	
	@Test
	void getEmployeeById_shouldThrowExceptionWhenEmployeeNotFound() {
		when(employeeRepository.findById(100L))
		.thenReturn(Optional.empty());
		
		assertThrows(EmployeeNotFoundException.class, () -> employeeServiceImpl.getEmployeeId(100L));
	}
	
	@Test
	void updateEmployee_shouldReturnUpdatedEmployee() {
		employeeRequest.setDepartment("Automation");
		
		when(employeeRepository.findById(1L))
		.thenReturn(Optional.of(employee));
		
		when(employeeRepository.save(any(Employee.class)))
		.thenAnswer(invocation -> invocation.getArgument(0));
		
		EmployeeResponse employeeResponse = employeeServiceImpl.updateEmployee(1L, employeeRequest);
		
		assertNotNull(employeeResponse);
		assertEquals("Automation", employeeResponse.getDepartment());
		
		verify(employeeRepository).save(any(Employee.class));
	}
	
	@Test
	void deleteEmployee_shouldDeleteEmployeeDetailsSuccessfully() {
		when(employeeRepository.findById(100L))
		.thenReturn(Optional.of(employee));
		
		employeeServiceImpl.deleteEmployee(100L);
		
		verify(employeeRepository).delete(employee);
	}
	
	@Test
	void deleteEmployee_shouldThrowExceptionWhenEmployeeNotFound() {
		when(employeeRepository.findById(100l))
		.thenReturn(Optional.empty());
		
		assertThrows(EmployeeNotFoundException.class, () -> employeeServiceImpl.deleteEmployee(100L));
		
		verify(employeeRepository, never()).delete(any(Employee.class));
	}
}
