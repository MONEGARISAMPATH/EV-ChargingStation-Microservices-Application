package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RegisteredStationRequest;
import com.example.demo.dto.SearchRequest;
import com.example.demo.dto.StationDto;
import com.example.demo.entity.RegisteredStation;
import com.example.demo.repository.RegisteredStationRepository;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.StationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

@RestController
@RequestMapping("/stations")
@Validated
public class StationController {
	 private final StationService stationService;
	 
	 private final RegisteredStationRepository registeredStationRepository;
	    
	    public StationController(StationService stationService, RegisteredStationRepository registeredStationRepository) {
		super();
		this.stationService = stationService;
		this.registeredStationRepository = registeredStationRepository;
	}

		@GetMapping("/search")
	    public ResponseEntity<?> searchStations(
	            @RequestParam(required = false) @Pattern(regexp = "^\\d{6}$", message = "Pincode is invalid. It must be a 6-digit number.") String pincode,
	            @RequestParam(required = false) String address,
	            @RequestParam(required = false) Double lat,
	            @RequestParam(required = false) Double lon,
	            @RequestParam(required = false, defaultValue = "5.0") Double radiusKm
	    ) {
	        SearchRequest req = new SearchRequest();
	        req.setPincode(pincode);
	        req.setAddress(address);
	        req.setLat(lat);
	        req.setLon(lon);
	        req.setRadiusKm(radiusKm);

	        List<StationDto> results = stationService.searchStations(req);
	        

			  if (results.isEmpty()) {
				  return ResponseEntity.status(HttpStatus.NOT_FOUND)
			  .body(new ApiResponse(404,
			  "No charging stations found for the given location and radius.", null)); }
			 
	        return ResponseEntity.ok().body(new ApiResponse(200, "Stations found", results));
	    }
	    
	    @PostMapping("/register")
	    public ResponseEntity<?> registerStation(@Valid @RequestBody RegisteredStationRequest body) {
	        var created = stationService.registerStation(body);
	        return ResponseEntity.status(201).body(new ApiResponse(201,"Station registered", created));
	    }
	    
	    @GetMapping("/{id}")
	    public ResponseEntity<?> getStation(@PathVariable Long id) {
	        try {
	            var dto = stationService.getStationSummary(id);
	            return ResponseEntity.ok(new ApiResponse(200, "OK", dto));
	        } catch (IllegalArgumentException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse(404, "Station not found", null));
	        }
	    }
	    
	    @GetMapping("/ids")
	    public List<Long> getAllStationIds() {
	        return registeredStationRepository.findAll()
	                   .stream()
	                   .map(RegisteredStation::getId)
	                   .collect(Collectors.toList());
	    }

}
