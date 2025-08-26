package com.example.demo.dto;

public class StationDto {

	private Long id;
    private String name;
    private String address;
    private String pincode;
    private Double latitude;
    private Double longitude;
    private String chargerType;
    private boolean mobileServiceAvailable;
    private int openingHour;
    private int closingHour;
    private int chargerCount;

    // getters & setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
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
    public boolean isMobileServiceAvailable() {
        return mobileServiceAvailable;
    }
    public void setMobileServiceAvailable(boolean mobileServiceAvailable) {
        this.mobileServiceAvailable = mobileServiceAvailable;
    }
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
}
