package com.example.demo.service;

import com.example.demo.client.StationServiceClient;
import com.example.demo.response.ApiResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class StationValidatorService {


    private final StationServiceClient stationClient;
    private static final Logger log = LoggerFactory.getLogger(StationValidatorService.class);

    public StationValidatorService(StationServiceClient stationClient) {
        this.stationClient = stationClient;
    }

    @CircuitBreaker(name = "stationClientCB", fallbackMethod = "validateStationFallback")
    public boolean validateStation(Long stationId) {
        try {
            ApiResponse resp = stationClient.getStation(stationId);
            if (resp == null || resp.getStatus() != 200 || resp.getData() == null) {
                throw new RuntimeException("Invalid response from StationService");
            }
            return true;
        } catch (Exception e) {
            throw new RuntimeException("StationService call failed", e);
        }
    }

    public boolean validateStationFallback(Long stationId, Throwable t) {
        log.warn("Fallback triggered for stationId={}, reason={}", stationId, t.getMessage());
        return false;
    }

}

