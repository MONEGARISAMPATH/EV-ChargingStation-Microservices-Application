package com.example.demo.controller;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BookSlotRequest;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.SlotService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/slots")
@Validated
public class SlotController {

    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @PostMapping("/generate/{stationId}")
    public ResponseEntity<ApiResponse> generate(
            @PathVariable Long stationId,
            @RequestParam(defaultValue = "7") @Min(1) @Max(30) int days,
            @RequestParam(defaultValue = "9") @Min(0) @Max(23) int startHour,
            @RequestParam(defaultValue = "18") @Min(1) @Max(24) int endHour,
            @RequestParam(defaultValue = "60") @Min(15) @Max(240) int slotMinutes) {

        ApiResponse response = slotService.generateSlotsRange(stationId, LocalDate.now(), days, startHour, endHour, slotMinutes);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping("/available/{stationId}")
    public ResponseEntity<ApiResponse> available(
            @PathVariable Long stationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        var list = slotService.getSlots(stationId, date).stream().filter(s -> !s.isBooked()).toList();
        return ResponseEntity.ok(new ApiResponse(200, "Available slots", list));
    }

    @GetMapping("/{stationId}")
    public ResponseEntity<ApiResponse> all(
            @PathVariable Long stationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(new ApiResponse(200, "All slots", slotService.getSlots(stationId, date)));
    }

    @PostMapping("/book/{stationId}/{slotId}")
    public ResponseEntity<ApiResponse> book(
            @PathVariable Long stationId,
            @PathVariable Long slotId,
            @Valid @RequestBody BookSlotRequest body) {
        ApiResponse response = slotService.book(stationId, slotId, body.getUserName());
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @DeleteMapping("/cancel/{bookingId}")
    public ResponseEntity<ApiResponse> cancel(@PathVariable Long bookingId) {
        slotService.cancel(bookingId);
        return ResponseEntity.ok(new ApiResponse(200, "Booking cancelled", null));
    }
}
