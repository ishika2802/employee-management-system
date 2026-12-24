package com.ishika.ems.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;


@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI employeeManagementOpenApi() {
		
		final String securitySchemeName = "bearerAuth";
		
		return new OpenAPI()
				.info(new Info()
						.title("Employee Management System")
						.description("""
								REST API for managine employee records.
								
								Features:
								 1. Employee CRUD Operations
								 2. Pagination and Sorting
								 3. Employee search and filtering
								 4. JWT Authentication
								 5. Role-based Authorization (ADMIN and USER)
								""")
						.version("1.0.0"))
				.addSecurityItem(new SecurityRequirement()
						.addList(securitySchemeName))
				.components(new Components()
						.addSecuritySchemes(securitySchemeName, new SecurityScheme()
								.name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
				
	}
}
