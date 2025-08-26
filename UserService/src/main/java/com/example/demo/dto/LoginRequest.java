package com.example.demo.dto;

import jakarta.validation.constraints.*;

public class LoginRequest {

	@NotNull(message = "Email is mandatory.")
	@NotBlank(message = "Email cannot be empty or just whitespace.")
	@Email(message = "Invalid email format. Please provide a valid email address (e.g., user@example.com)")
	@Size(max = 100, message = "Email must not exceed 100 characters.")
	private String email;

	@NotNull(message = "password cannot be empty ")
	@Size(min = 8, max = 16, message = "password must be in between 8 to 16 characters")
	@Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$^&+=]).{8,16}$", message = "Password contain atleast on digit,one lowercase,one uppercase,one special Character(@#$%^&+=)")
	private String password;

	public LoginRequest() {
		super();
	}

	public LoginRequest(String email, String password) {
		super();
		this.email = email;
		this.password = password;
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
