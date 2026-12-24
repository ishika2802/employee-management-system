package com.ishika.ems.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Map;

import com.jayway.jsonpath.JsonPath;
import tools.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;
	
	private static final String ADMIN_USERNAME = "admin";
	private static final String ADMIN_PASSWORD = "AdminTest123!";
	
	//Test1 : Access without JWT Token
	@Test
	void accessEmployessWithoutToken_shouldReturn401() throws Exception {
		mockMvc.perform(get("/api/employees"))
		.andExpect(status().isUnauthorized());
	}
	
	//Test2 : Access with invalid JWT Token
	@Test
	void accessEmployeesWithInvalidToken_shoudlReturn401() throws Exception{
		mockMvc.perform(get("/api/employees").header("Authorization","Bearer invalid.token.value"))
		.andExpect(status().isUnauthorized());
	}
	
	//Test3 : User can access employees API's
	@Test
	void userTokeb_shouldAccessEmployees() throws Exception{
		String token = registerAndLoginUser();
		
		mockMvc.perform(get("/api/employees")
				.header("Authorization","Bearer " + token))
				.andExpect(status().isOk());
	}
	
	//Test4: User cannot delete employees
	@Test
	void userToken_ShouldNotDeleteEmployee() throws Exception{
		String adminToken = loginAdmin();
		String userToken = registerAndLoginUser();
		
		Long employeeId = createEmployee(adminToken);
		
		mockMvc.perform(delete("/api/employees/" + employeeId)
				.header("Authorization", "Bearer " + userToken))
		.andExpect(status().isForbidden());
	}
	
	// Test 5: ADMIN can delete employees
    @Test
    void adminToken_shouldDeleteEmployee() throws Exception {

        String adminToken = loginAdmin();

        Long employeeId = createEmployee(adminToken);

        mockMvc.perform(delete("/api/employees/" + employeeId)
                .header("Authorization", "Bearer " + adminToken))
                .andExpect(status().isNoContent());
    }
    
	private String registerAndLoginUser() throws Exception{
		String username = "testuser" + System.nanoTime();
		String email = username + "@test.com";
		String password = "UserTest123!";
		
		String registerBody = objectMapper.writeValueAsString(
				Map.of(
						"username",username,
						"email",email,
						"password",password)
				);
		mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(registerBody))
                .andExpect(status().is2xxSuccessful());	
		
		String loginBody = objectMapper.writeValueAsString(
				Map.of(
						"username",username,
						"password",password));
		
		MvcResult result = mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginBody))
                .andExpect(status().isOk())
                .andReturn();
		
		return JsonPath.read(result.getResponse().getContentAsString(),"$.token");
				
	}
	
	private String loginAdmin() throws Exception{
		String requestBody = objectMapper.writeValueAsString(
				Map.of(
						"username",ADMIN_USERNAME,
						"password", ADMIN_PASSWORD));
		
		MvcResult mvcResult = mockMvc.perform(post("/api/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content(requestBody))
				.andExpect(status().isOk())
				.andReturn();
		
		return JsonPath.read(mvcResult.getResponse().getContentAsString(), "$.token");
	}
	
	private Long createEmployee(String adminToken) throws Exception{
		String employeeBody = """
				{
					"firstName": "Test",
					"lastName": "Employee",
					"email": "employee%s@test.com",
                    "department": "QA",
                    "designation": "Automation Engineer",
                    "salary": 50000,
                    "joiningDate": "2026-01-01",
                    "active": true
				}
				""".formatted(System.nanoTime());
		
		MvcResult mvcResult = mockMvc.perform(post("/api/employees")
				.header("Authorization", "Bearer " + adminToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(employeeBody))
                .andExpect(status().isCreated())
                .andReturn();
		
		Integer employeeId = JsonPath.read(
                mvcResult.getResponse().getContentAsString(),
                "$.id"
        );
		
		return employeeId.longValue();
	}
}
