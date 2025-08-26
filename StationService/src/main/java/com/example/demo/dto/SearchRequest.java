package com.example.demo.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;

public class SearchRequest {
	 private String pincode;
	    private String address;
	    @DecimalMin("-90.0") @DecimalMax("90.0")
	    private Double lat;
	    @DecimalMin("-180.0") @DecimalMax("180.0")
	    private Double lon;

	    private Double radiusKm = 5.0;

		public String getPincode() {
			return pincode;
		}

		public void setPincode(String pincode) {
			this.pincode = pincode;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public Double getLat() {
			return lat;
		}

		public void setLat(Double lat) {
			this.lat = lat;
		}

		public Double getLon() {
			return lon;
		}

		public void setLon(Double lon) {
			this.lon = lon;
		}

		public Double getRadiusKm() {
			return radiusKm;
		}

		public void setRadiusKm(Double radiusKm) {
			this.radiusKm = radiusKm;
		}
	    
	    

}
