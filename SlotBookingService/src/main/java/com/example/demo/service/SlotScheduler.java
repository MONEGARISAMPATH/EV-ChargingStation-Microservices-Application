package com.example.demo.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.client.StationServiceClient;
import com.example.demo.dto.StationDto;
import com.example.demo.entity.Slot;
import com.example.demo.repository.SlotRepository;

import jakarta.transaction.Transactional;


@Component
public class SlotScheduler {
	
	 private final SlotService slotService;
	    private final SlotRepository slotRepository;
	    private final StationServiceClient stationServiceClient;

	    public SlotScheduler(SlotService slotService, SlotRepository slotRepository,
	                         StationServiceClient stationServiceClient) {
	        this.slotService = slotService;
	        this.slotRepository = slotRepository;
	        this.stationServiceClient = stationServiceClient;
	    }

	    @Scheduled(cron = "0 0 2 * * *")
	    public void scheduleDailyTopUp() {
	        generateSlotsForAllStations(7, 60);
	    }

	    public void generateSlotsForAllStations(int days, int slotMinutes) {
	        List<StationDto> stations = stationServiceClient.getAllStations();

	        for (StationDto station : stations) {
	            generateSlotsForStation(
	                station.getId(),
	                days,
	                station.getOpeningHour(),
	                station.getClosingHour(),
	                slotMinutes,
	                station.getChargerCount()
	            );
	        }
	    }

	    @Transactional
	    public void generateSlotsForStation(Long stationId, int days, int startHour, int endHour,
	                                        int slotMinutes, int chargerCount) {
	        LocalDate today = LocalDate.now();
	        List<Slot> slotsToSave = new ArrayList<>();

	        for (int d = 0; d < days; d++) {
	            LocalDate date = today.plusDays(d);
	            for (int hour = startHour; hour < endHour; hour++) {
	                for (int minute = 0; minute < 60; minute += slotMinutes) {
	                    LocalDateTime start = LocalDateTime.of(date, LocalTime.of(hour, minute));
	                    LocalDateTime end = start.plusMinutes(slotMinutes);

	                    for (int c = 1; c <= chargerCount; c++) {
	                        if (!slotRepository.existsByStationIdAndDateAndStartTime(stationId, date, start.toLocalTime())) {
	                            Slot slot = new Slot();
	                            slot.setStationId(stationId);
	                            slot.setDate(date);
	                            slot.setStartTime(start.toLocalTime());
	                            slot.setEndTime(end.toLocalTime());
	                            slot.setBooked(false);
	                            slotsToSave.add(slot);
	                        }
	                    }
	                }
	            }
	        }
	        slotRepository.saveAll(slotsToSave);
	    }
}