package com.ishika.ems.controller;

import tools.jackson.databind.ObjectMapper;
import com.ishika.ems.dto.EmployeeRequest;
import com.ishika.ems.dto.EmployeeResponse;
import com.ishika.ems.service.CustomUserDetailsService;
import com.ishika.ems.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.ishika.ems.config.SecurityConfig;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import com.ishika.ems.security.JwtService;

import static org.mockito.Mockito.doNothing;


@WebMvcTest(EmployeeController.class)
@Import(SecurityConfig.class)
@AutoConfigureMockMvc(addFilters = false)
public class EmployeeControllerTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	@MockitoBean
	private EmployeeService employeeService;
	
	@MockitoBean
	private JwtService jwtService;
	
	@MockitoBean
	private CustomUserDetailsService customUserDetailsService;

	@MockitoBean
	private PasswordEncoder passwordEncoder;
	
	private EmployeeRequest createRequest() {
		EmployeeRequest request = new EmployeeRequest();
		
		request.setFirstName("Ishika");
		request.setLastName("abc");
		request.setEmail("xyz@test.com");
		request.setDepartment("Sales");
		request.setDesignation("Sales Head");
		request.setSalary(new BigDecimal("100000.00"));
		request.setJoiningDate(LocalDate.of(2024, 10, 04));
		
		return request;
	}
	
	private EmployeeResponse createResponse() {
		return new EmployeeResponse(
				1L,
				"Ishika",
				"abc",
				"xyz@test.com",
				"Sales",
				"Sales Head",
				new BigDecimal("100000.00"),
				LocalDate.of(2024, 10, 04),
				true,
				null,
				null
				);
	}
	
	@Test
    void createEmployee_shouldReturn201() throws Exception {

        when(employeeService.createEmployee(any(EmployeeRequest.class)))
                .thenReturn(createResponse());

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Ishika"))
                .andExpect(jsonPath("$.email").value("xyz@test.com"));
    }

//    @Test
//    void getAllEmployees_shouldReturn200() throws Exception {
//
//        when(employeeService.getAllEmployeesDetails())
//                .thenReturn(List.of(createResponse()));
//
//        mockMvc.perform(get("/api/employees"))
//                .andExpect(status().isOk());
//    }
	
	@Test
	void getAllEmployees_shouldReturn200() throws Exception {

	    Page<EmployeeResponse> employeePage =
	            new PageImpl<>(List.of(createResponse()));

	    when(employeeService.getAllEmployees(0, 5, "id", "asc"))
	            .thenReturn(employeePage);

	    mockMvc.perform(get("/api/employees"))
	            .andExpect(status().isOk())
	            .andExpect(jsonPath("$.content[0].firstName").value("Ishika"));
	}

    @Test
    void getEmployeeById_shouldReturn200() throws Exception {

        when(employeeService.getEmployeeId(1L))
                .thenReturn(createResponse());

        mockMvc.perform(get("/api/employees/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

//    @Test
//    void deleteEmployee_shouldReturn204() throws Exception {
//
//        mockMvc.perform(delete("/api/employees/1"))
//                .andExpect(status().isNoContent());
//    }
    
    @Test
    void deleteEmployee_shouldReturn204() throws Exception {

        doNothing().when(employeeService).deleteEmployee(1L);

        mockMvc.perform(delete("/api/employees/1"))
                .andExpect(status().isNoContent());
    }
}
