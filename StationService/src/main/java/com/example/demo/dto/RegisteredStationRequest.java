package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RegisteredStationRequest {
	
	@NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotBlank
    @Size(min=3,max=10)
    private String pincode;
    @NotNull
    private Double latitude;
    @NotNull
    private Double longitude;
    private String chargerType;
    private Boolean mobileServiceAvailable = false;
    
    private Integer availableSlotsToday;
    
    
    private int openingHour;
    private int closingHour;
    private int chargerCount;
    

	public int getOpeningHour() {
		return openingHour;
	}
	public void setOpeningHour(int openingHour) {
		this.openingHour = openingHour;
	}
	public int getClosingHour() {
		return closingHour;
	}
	public void setClosingHour(int closingHour) {
		this.closingHour = closingHour;
	}
	public int getChargerCount() {
		return chargerCount;
	}
	public void setChargerCount(int chargerCount) {
		this.chargerCount = chargerCount;
	}
	public Integer getAvailableSlotsToday() {
		return availableSlotsToday;
	}
	public void setAvailableSlotsToday(Integer availableSlotsToday) {
		this.availableSlotsToday = availableSlotsToday;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public String getChargerType() {
		return chargerType;
	}
	public void setChargerType(String chargerType) {
		this.chargerType = chargerType;
	}
	public Boolean getMobileServiceAvailable() {
		return mobileServiceAvailable;
	}
	public void setMobileServiceAvailable(Boolean mobileServiceAvailable) {
		this.mobileServiceAvailable = mobileServiceAvailable;
	}
    
    

}

