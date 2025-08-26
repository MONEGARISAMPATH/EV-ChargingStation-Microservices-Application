package com.example.demo.dto;

public class StationDto {
	
	private String id;
    private String name;
    private String address;
    private String pincode;
    private double latitude;
    private double longitude;
    private String chargerType;
    private boolean registered;
    private Double distanceKm;
    private Boolean mobileServiceAvailable;
    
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
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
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
	public double getLatitude() {
		return latitude;
	}
	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}
	public double getLongitude() {
		return longitude;
	}
	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	public String getChargerType() {
		return chargerType;
	}
	public void setChargerType(String chargerType) {
		this.chargerType = chargerType;
	}
	public boolean isRegistered() {
		return registered;
	}
	public void setRegistered(boolean registered) {
		this.registered = registered;
	}
	public Double getDistanceKm() {
		return distanceKm;
	}
	public void setDistanceKm(Double distanceKm) {
		this.distanceKm = distanceKm;
	}
	public Boolean getMobileServiceAvailable() {
		return mobileServiceAvailable;
	}
	public void setMobileServiceAvailable(Boolean mobileServiceAvailable) {
		this.mobileServiceAvailable = mobileServiceAvailable;
	}
    
    

}
