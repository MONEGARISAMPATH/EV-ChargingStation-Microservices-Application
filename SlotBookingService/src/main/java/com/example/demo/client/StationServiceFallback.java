/*
package com.example.demo.client;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.dto.StationDto;
import com.example.demo.response.ApiResponse;

@Component
public class StationServiceFallback implements StationServiceClient {
    @Override
    public ApiResponse getStation(Long id) {
        return new ApiResponse(503, "Station service unavailable", null);
    }

	@Override
	public List<StationDto> getAllStations() {
		
		return Collections.emptyList();
	}
   
}
*/
