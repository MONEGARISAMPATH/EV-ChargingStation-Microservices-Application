package com.example.demo.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.StationDto;
import com.example.demo.response.ApiResponse;

@FeignClient(name = "STATIONSERVICE")
public interface StationServiceClient {

	@GetMapping("/stations/{id}")
	ApiResponse getStation(@PathVariable("id") Long id);

	@GetMapping("/all")
	List<StationDto> getAllStations();
}
