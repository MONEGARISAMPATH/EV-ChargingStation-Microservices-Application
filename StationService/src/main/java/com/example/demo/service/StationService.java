package com.example.demo.service;

import com.example.demo.dto.RegisteredStationRequest;
import com.example.demo.dto.SearchRequest;
import com.example.demo.dto.StationDto;
import com.example.demo.entity.RegisteredStation;
import com.example.demo.repository.RegisteredStationRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StationService {

    private final ExternalStationClient externalClient;
    private final RegisteredStationRepository repo;

    public StationService(ExternalStationClient externalClient, RegisteredStationRepository repo) {
        this.externalClient = externalClient;
        this.repo = repo;
    }


    public List<StationDto> searchStations(SearchRequest req) {
        if (req.getLat() != null && (req.getLat() < -90 || req.getLat() > 90)) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90 degrees.");
        }
        if (req.getLon() != null && (req.getLon() < -180 || req.getLon() > 180)) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180 degrees.");
        }
        if (req.getRadiusKm() != null && req.getRadiusKm() <= 0) {
            throw new IllegalArgumentException("Radius must be positive.");
        }

        Double lat = req.getLat();
        Double lon = req.getLon();


        if (lat == null || lon == null) {
            double[] coords = req.getPincode() != null
                    ? externalClient.resolveLatLonFromPincode(req.getPincode())
                    : externalClient.resolveLatLonFromAddress(req.getAddress());

            if (coords == null) {

                if (req.getPincode() != null) {
                    List<StationDto> registered = repo.findByPincode(req.getPincode())
                            .stream()
                            .map(this::toDtoRegistered)
                            .collect(Collectors.toList());

                    return registered;
                }
                throw new IllegalArgumentException("Unable to resolve coordinates from the given input.");
            }

            lat = coords[0];
            lon = coords[1];
        }


        final double resolvedLat = lat;
        final double resolvedLon = lon;
        final double resolvedRadius = req.getRadiusKm() != null ? req.getRadiusKm() : 5.0;

        List<StationDto> external = externalClient.fetchExternalStations(resolvedLat, resolvedLon, resolvedRadius);

        List<StationDto> registered = repo.findAll().stream()
                .map(this::toDtoRegistered)
                .filter(s -> distanceKm(resolvedLat, resolvedLon, s.getLatitude(), s.getLongitude()) <= resolvedRadius)
                .collect(Collectors.toList());

        Map<String, StationDto> merged = new HashMap<>();
        for (StationDto s : external) {
            s.setDistanceKm(distanceKm(resolvedLat, resolvedLon, s.getLatitude(), s.getLongitude()));
            merged.put(s.getId(), s);
        }
        for (StationDto s : registered) {
            s.setDistanceKm(distanceKm(resolvedLat, resolvedLon, s.getLatitude(), s.getLongitude()));
            merged.putIfAbsent(s.getId(), s);
        }

        List<StationDto> result = new ArrayList<>(merged.values());
        result.sort(Comparator.comparing(StationDto::getDistanceKm, Comparator.nullsLast(Double::compareTo)));
        return result;
    }


    public RegisteredStation registerStation(RegisteredStationRequest body) {
        RegisteredStation entity = new RegisteredStation();
        entity.setName(body.getName());
        entity.setAddress(body.getAddress());
        entity.setPincode(body.getPincode());
        entity.setLatitude(body.getLatitude());
        entity.setLongitude(body.getLongitude());
        entity.setChargerType(body.getChargerType());
        entity.setMobileServiceAvailable(body.getMobileServiceAvailable() != null ? body.getMobileServiceAvailable() : false);
        entity.setChargerCount(body.getChargerCount());
        entity.setOpeningHour(body.getOpeningHour());
        entity.setClosingHour(body.getClosingHour());

        return repo.save(entity);
    }


    public StationDto getStationSummary(Long id) {
        return repo.findById(id)
                .map(this::toDtoRegistered)
                .orElseThrow(() -> new IllegalArgumentException("Station not found"));
    }


    private StationDto toDtoRegistered(RegisteredStation r) {
        StationDto s = new StationDto();
        s.setId("R-" + r.getId());
        s.setName(r.getName());
        s.setAddress(r.getAddress());
        s.setPincode(r.getPincode());
        s.setLatitude(r.getLatitude());
        s.setLongitude(r.getLongitude());
        s.setChargerType(r.getChargerType());
        s.setRegistered(true);
        s.setMobileServiceAvailable(r.isMobileServiceAvailable());
        s.setChargerCount(r.getChargerCount());
        s.setOpeningHour(r.getOpeningHour());
        s.setClosingHour(r.getClosingHour());
        return s;
    }

    private double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}
