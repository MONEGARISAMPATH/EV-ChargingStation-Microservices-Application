package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "registered_stations")
public class RegisteredStation {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NotBlank
	    private String name;

	    @NotBlank
	    private String address;

	    @NotBlank
	    private String pincode;

	    @NotNull
	    private Double latitude;

	    @NotNull
	    private Double longitude;

	    private String chargerType;

	    private boolean mobileServiceAvailable;
	    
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


}
