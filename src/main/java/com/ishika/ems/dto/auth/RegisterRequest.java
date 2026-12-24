
package com.ishika.ems.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request payload for user registration")
public class RegisterRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50,
          message = "Username must be between 3 and 50 characters")
    @Schema(description = "Unique username for the account", example = "ishika")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Schema(description = "User email address", example = "ishika@example.com")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8,
          message = "Password must contain at least 8 characters")
    @Schema(description = "Account password (minimum 8 characters)",
            example = "StrongPass123!")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
