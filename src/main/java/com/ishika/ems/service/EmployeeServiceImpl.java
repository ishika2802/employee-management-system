package com.ishika.ems.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ishika.ems.dto.EmployeeRequest;
import com.ishika.ems.dto.EmployeeResponse;
import com.ishika.ems.entity.Employee;
import com.ishika.ems.exception.DuplicateEmailException;
import com.ishika.ems.exception.EmployeeNotFoundException;
import com.ishika.ems.repository.EmployeeRepository;
import com.ishika.ems.repository.EmployeeSpecification;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;
	
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	@Override
	public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
		if (employeeRepository.existsByEmail(employeeRequest.getEmail())) {
			throw new DuplicateEmailException("Employee already exists with email : " + employeeRequest.getEmail());
		}
		
		Employee employee = new Employee();
		mapRequestToEntity(employeeRequest, employee);
		
		Employee savedEmployeeDetail = employeeRepository.save(employee);
		
		return mapToResponse(savedEmployeeDetail);
	}

	@Override
	@Transactional(readOnly = true)
	public EmployeeResponse getEmployeeId(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee with this Id doesnt excists: " + id));
		return mapToResponse(employee);
	}

//	@Override
//	@Transactional(readOnly = true)
//	public List<EmployeeResponse> getAllEmployeesDetails() {
//		return employeeRepository.findAll()
//				.stream()
//				.map(this::mapToResponse)
//				.toList();
//	}

	@Override
	public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee not found with Id: " + id));
		
		boolean emailUpdated = !employee.getEmail().equalsIgnoreCase(employeeRequest.getEmail());
		
		if (emailUpdated && employeeRepository.existsByEmail(employeeRequest.getEmail())) {
			throw new DuplicateEmailException(
					"Email already in use : " + employeeRequest.getEmail());
		}
		
		mapRequestToEntity(employeeRequest, employee);
		
		Employee updatedEmployee = employeeRepository.save(employee);
		
		return mapToResponse(updatedEmployee);
		
	}

	@Override
	public void deleteEmployee(Long id) {
		
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException(
						"Employee not found with Id: " + id));
		
		employeeRepository.delete(employee);
		
	}
	
	private void mapRequestToEntity(EmployeeRequest employeeRequest, Employee employee) {
		employee.setFirstName(employeeRequest.getFirstName());
		employee.setLastName(employeeRequest.getLastName());
		employee.setEmail(employeeRequest.getEmail());
		employee.setDepartment(employeeRequest.getDepartment());
		employee.setDesignation(employeeRequest.getDesignation());
		employee.setSalary(employeeRequest.getSalary());
		employee.setJoiningDate(employeeRequest.getJoiningDate());
	}
	
	private EmployeeResponse mapToResponse(Employee employee) {
		return new EmployeeResponse(
				employee.getId(),
				employee.getFirstName(),
				employee.getLastName(),
				employee.getEmail(),
				employee.getDepartment(),
				employee.getDesignation(),
				employee.getSalary(),
				employee.getJoiningDate(),
				employee.isActive(),
				employee.getCreatedAt(),
				employee.getUpdatedAt()
				);
	}

	@Override
	public Page<EmployeeResponse> getAllEmployees(
			int page, 
			int size, 
			String sortBy, 
			String direction) {
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size, sort);
		return employeeRepository.findAll(pageable)
				.map(this::mapToResponse);
	}

	@Override
	public Page<EmployeeResponse> searchEmployees(String firstName, String lastName, String department,Boolean active, int page, int size,
			String sortBy, String direction) {
		
		Sort sort = direction.equalsIgnoreCase("desc")
	            ? Sort.by(sortBy).descending()
	            : Sort.by(sortBy).ascending();

	    Pageable pageable = PageRequest.of(page, size, sort);

	    Page<Employee> employees = employeeRepository.findAll(
	            EmployeeSpecification.filterEmployees(
	                    firstName, department, active
	            ),
	            pageable
	    );

	    return employees.map(this::mapToResponse);
	}

}
