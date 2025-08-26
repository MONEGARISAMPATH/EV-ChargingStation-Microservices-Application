package com.example.demo.dto;

import com.example.demo.entity.User.Role;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public class SignupRequest  {


	@NotBlank(message = "Name cannot be empty")
	@Size(min = 4, max = 100, message = "firstName must be in between 4 to 100 characters")
	private String name;


	@NotNull(message = "Email is mandatory.")
	@NotBlank(message = "Email cannot be empty or just whitespace.")
	@Email(message = "Invalid email format. Please provide a valid email address (e.g., user@example.com)")
	@Size(max = 100, message = "Email must not exceed 100 characters.")
	private String email;

	@NotNull(message = "password cannot be empty ")
	@Size(min = 8, max = 16, message = "password must be in between 8 to 16 characters")
	@Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$^&+=]).{8,16}$", message = "Password contain atleast on digit,one lowercase,one uppercase,one special Character(@#$%^&+=)")
	private String password;

	@NotNull(message = "Role is required")
	//@Pattern(regexp = "^(USER|STATION_OWNER|ADMIN)$", message = "Role method must be one of: USER, STATION_OWNER, ADMIN")
	private Role role;

	@NotBlank(message = "Phone number is mandatory")
	@Pattern(regexp = "^\\d{10}$", message = "Phone number must be exactly 10 digits and contain only numbers")
	private String phone;


	public SignupRequest () {
		super();
	}

	

	public SignupRequest (@NotBlank String name, @Email @NotBlank String email, @NotBlank String password,
			@NotBlank Role role, @NotBlank String phone) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.phone = phone;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}



	public Role getRole() {
		return role;
	}



	public void setRole(Role role) {
		this.role = role;
	}

	
}
