package com.example.demo.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class BookingDto {
	
	 private Long bookingId;
	    private Long slotId;
	    private Long stationId;
	    private String userName;
	    private LocalDateTime bookedAt;
	    private LocalDate date;
	    private LocalTime startTime;
	    private LocalTime endTime;
	    
	    
		public Long getBookingId() {
			return bookingId;
		}
		public void setBookingId(Long bookingId) {
			this.bookingId = bookingId;
		}
		public Long getSlotId() {
			return slotId;
		}
		public void setSlotId(Long slotId) {
			this.slotId = slotId;
		}
		public Long getStationId() {
			return stationId;
		}
		public void setStationId(Long stationId) {
			this.stationId = stationId;
		}
		public String getUserName() {
			return userName;
		}
		public void setUserName(String userName) {
			this.userName = userName;
		}
		public LocalDateTime getBookedAt() {
			return bookedAt;
		}
		public void setBookedAt(LocalDateTime bookedAt) {
			this.bookedAt = bookedAt;
		}
		public LocalDate getDate() {
			return date;
		}
		public void setDate(LocalDate date) {
			this.date = date;
		}
		public LocalTime getStartTime() {
			return startTime;
		}
		public void setStartTime(LocalTime startTime) {
			this.startTime = startTime;
		}
		public LocalTime getEndTime() {
			return endTime;
		}
		public void setEndTime(LocalTime endTime) {
			this.endTime = endTime;
		}
	    
	    

}
