package com.ishika.ems.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="employees")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "First name is required")
	@Size(max = 50)
	@Column(nullable = false, length = 50)
	private String firstName;
	
	@NotBlank(message = "Last name is required")
	@Size(max = 50)
	@Column(nullable = false, length = 50)
	private String lastName;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Enter valid e-mail id")
	@Column(nullable = false, unique = true)
	private String email;
	
	@NotBlank(message = "Department is required")
	@Column(nullable = false)
	private String department;
	
	@NotBlank(message = "Designation is required")
	@Column(nullable = false)
	private String designation;
	
	@NotNull(message = "Salary is required")
	@PositiveOrZero(message = "Salary cannot be negative")
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal salary;
	
	private LocalDate joiningDate;
	
	@Column(nullable = false)
	private boolean active=true;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	public Employee() {
		
	}
	
	@PrePersist
	public void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}
	
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
	
	//Getters and setters
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getFirstName() {
		return firstName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	public String getDesignation() {
		return designation;
	}
	
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	public BigDecimal getSalary() {
		return salary;
	}
	
	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}
	
	public LocalDate getJoiningDate() {
		return joiningDate;
	}
	
	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}
	
	public boolean isActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}
}
