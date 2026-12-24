
package com.ishika.ems.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Employee details returned by the API")
public class EmployeeResponse {

    @Schema(description = "Unique employee ID", example = "1")
    private Long id;

    @Schema(description = "Employee first name", example = "John")
    private String firstName;

    @Schema(description = "Employee last name", example = "Doe")
    private String lastName;

    @Schema(description = "Employee email", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Department", example = "Engineering")
    private String department;

    @Schema(description = "Job designation", example = "Software Engineer")
    private String designation;

    @Schema(description = "Annual salary", example = "75000.00")
    private BigDecimal salary;

    @Schema(description = "Joining date", example = "2026-01-15")
    private LocalDate joiningDate;

    @Schema(description = "Employee active status", example = "true")
    private boolean active;

    @Schema(description = "Record creation timestamp",
            example = "2026-01-15T10:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp",
            example = "2026-01-15T10:30:00")
    private LocalDateTime updatedAt;

    public EmployeeResponse() {
    }

    public EmployeeResponse(Long id, String firstName, String lastName,
            String email, String department, String designation,
            BigDecimal salary, LocalDate joiningDate, boolean active,
            LocalDateTime createdAt, LocalDateTime updatedAt) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
