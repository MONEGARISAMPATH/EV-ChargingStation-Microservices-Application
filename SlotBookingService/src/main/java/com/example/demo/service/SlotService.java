package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.demo.client.StationServiceClient;
import com.example.demo.dto.BookingDto;
import com.example.demo.entity.Booking;
import com.example.demo.entity.Slot;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.SlotRepository;
import com.example.demo.response.ApiResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.transaction.Transactional;

@Service
public class SlotService {
private static  final Logger log= LoggerFactory.getLogger(SlotService.class);
	private final SlotRepository slotRepo;
	private final BookingRepository bookingRepo;
	private final StationServiceClient stationClient;

	private final StationValidatorService stationValidator;

	public SlotService(SlotRepository slotRepo, BookingRepository bookingRepo,
					   StationServiceClient stationClient, StationValidatorService stationValidator) {
		this.slotRepo = slotRepo;
		this.bookingRepo = bookingRepo;
		this.stationClient = stationClient;
		this.stationValidator = stationValidator;
	}




	@Transactional
	public ApiResponse generateSlotsRange(Long stationId, LocalDate startDate, int days,
										  int startHourInclusive, int endHourExclusive, int slotMinutes) {


		boolean stationValid = stationValidator.validateStation(stationId);
		if (!stationValid) {
			return new ApiResponse(503,
					"Oops! We couldn't generate slots because the Station Service is currently unavailable. Please try again later.",
					null);
		}

		for (int d = 0; d < days; d++) {
			LocalDate date = startDate.plusDays(d);
			LocalTime t = LocalTime.of(startHourInclusive, 0);
			LocalTime endBoundary = LocalTime.of(endHourExclusive, 0);
			while (t.isBefore(endBoundary)) {
				LocalTime next = t.plusMinutes(slotMinutes);
				if (!slotRepo.existsByStationIdAndDateAndStartTime(stationId, date, t)) {
					Slot s = new Slot();
					s.setStationId(stationId);
					s.setDate(date);
					s.setStartTime(t);
					s.setEndTime(next);
					s.setBooked(false);
					slotRepo.save(s);
				}
				t = next;
			}
		}

		return new ApiResponse(200, "Slots generated successfully", null);
	}


	public List<Slot> getSlots(Long stationId, LocalDate date) {
		return slotRepo.findByStationIdAndDateOrderByStartTimeAsc(stationId, date);
	}

	public long countAvailableToday(Long stationId) {
		return slotRepo.countByStationIdAndDateAndBookedFalse(stationId, LocalDate.now());
	}

	@Transactional
	public ApiResponse book(Long stationId, Long slotId, String userName) {
		Slot slot = slotRepo.findById(slotId)
				.orElseThrow(() -> new IllegalArgumentException("Slot not found"));

		if (!slot.getStationId().equals(stationId)) {
			throw new IllegalArgumentException("Slot does not belong to stationId=" + stationId);
		}

		boolean stationValid =stationValidator. validateStation(stationId);

		if (slot.isBooked()) {
			throw new IllegalStateException("Slot already booked");
		}

		slot.setBooked(true);
		slotRepo.saveAndFlush(slot);

		Booking b = new Booking();
		b.setSlotId(slot.getId());
		b.setStationId(slot.getStationId());
		b.setUserName(userName);
		b.setBookedAt(LocalDateTime.now());
		b = bookingRepo.save(b);

		BookingDto dto = new BookingDto();
		dto.setBookingId(b.getId());
		dto.setSlotId(slot.getId());
		dto.setStationId(slot.getStationId());
		dto.setUserName(userName);
		dto.setBookedAt(b.getBookedAt());
		dto.setDate(slot.getDate());
		dto.setStartTime(slot.getStartTime());
		dto.setEndTime(slot.getEndTime());

		if (stationValid) {
			return new ApiResponse(200, "Slot booked successfully", dto);
		} else {
			return new ApiResponse(206, "Slot booked, but station validation failed due to service unavailability.", dto);
		}
	}

	@Transactional
	public void cancel(Long bookingId) {
		Booking b = bookingRepo.findById(bookingId)
				.orElseThrow(() -> new IllegalArgumentException("Booking not found"));
		Slot slot = slotRepo.findById(b.getSlotId())
				.orElseThrow(() -> new IllegalStateException("Linked slot missing"));
		slot.setBooked(false);
		slotRepo.save(slot);
		bookingRepo.delete(b);
	}
}
