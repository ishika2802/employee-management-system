
package com.ishika.ems.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for creating or updating an employee")
public class EmployeeRequest {

    @Schema(description = "Employee first name", example = "John")
    @NotBlank(message = "First Name is required")
    @Size(max = 50)
    private String firstName;

    @Schema(description = "Employee last name", example = "Doe")
    @NotBlank(message = "Last Name is required")
    @Size(max = 50)
    private String lastName;

    @Schema(description = "Employee email address", example = "john.doe@example.com")
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    @Schema(description = "Employee department", example = "Engineering")
    @NotBlank(message = "Department is required")
    private String department;

    @Schema(description = "Employee job designation", example = "Software Engineer")
    @NotBlank(message = "Designation is required")
    private String designation;

    @Schema(description = "Employee annual salary", example = "75000.00")
    @NotNull(message = "Salary is required")
    @PositiveOrZero(message = "Salary cannot be negative")
    private BigDecimal salary;

    @Schema(description = "Employee joining date", example = "2026-01-15")
    private LocalDate joiningDate;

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
}
