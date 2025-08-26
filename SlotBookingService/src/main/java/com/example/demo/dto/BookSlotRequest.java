package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class BookSlotRequest {
    @NotBlank private String userName;
    
    
    

	public BookSlotRequest() {
		super();
	}

	public BookSlotRequest(@NotBlank String userName) {
		super();
		this.userName = userName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

}
