package com.example.demo.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.RegisteredStationRequest;
import com.example.demo.dto.SearchRequest;
import com.example.demo.dto.StationDto;
import com.example.demo.dto.StationSummaryDto;
import com.example.demo.entity.RegisteredStation;
import com.example.demo.repository.RegisteredStationRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class ExternalStationClient {

    private final RestTemplate restTemplate;
    private static final String USER_AGENT = "ev-charging-app/1.0 (contact: youremail@domain.com)";
    private static final String OVERPASS_URL = "https://overpass-api.de/api/interpreter";

    public ExternalStationClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    @CircuitBreaker(name = "overpass", fallbackMethod = "overpassFallback")
    public List<StationDto> fetchExternalStations(double lat, double lon, double radiusKm) {
        int radiusMeters = (int) (radiusKm * 1000);

        String overpassQuery =
                "[out:json][timeout:25];" +
                        "(" +
                        "node(around:" + radiusMeters + "," + lat + "," + lon + ")[amenity=charging_station];" +
                        "way(around:" + radiusMeters + "," + lat + "," + lon + ")[amenity=charging_station];" +
                        "relation(around:" + radiusMeters + "," + lat + "," + lon + ")[amenity=charging_station];" +
                        ");out center;";

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("data", overpassQuery);

        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", USER_AGENT);
        headers.set("Accept", "application/json");
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);
        Map<String, Object> response = restTemplate.postForObject(OVERPASS_URL, entity, Map.class);

        List<StationDto> results = new ArrayList<>();
        if (response == null || !response.containsKey("elements")) {
            return results;
        }

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> elements = (List<Map<String, Object>>) response.get("elements");
        for (Map<String, Object> el : elements) {
            StationDto s = new StationDto();
            s.setId("O-" + el.get("id"));

            @SuppressWarnings("unchecked")
            Map<String, Object> tags = (Map<String, Object>) el.get("tags");

            String name = "EV Charging Station";
            if (tags != null) {
                if (tags.get("name") != null) name = tags.get("name").toString();
                else if (tags.get("operator") != null) name = tags.get("operator").toString();
                else if (tags.get("brand") != null) name = tags.get("brand").toString();
            }
            s.setName(name);

            StringBuilder addr = new StringBuilder();
            if (tags != null) {
                if (tags.get("addr:street") != null) addr.append(tags.get("addr:street")).append(", ");
                if (tags.get("addr:city") != null) addr.append(tags.get("addr:city")).append(", ");
                if (tags.get("addr:postcode") != null) addr.append(tags.get("addr:postcode"));
            }
            s.setAddress(addr.length() > 0 ? addr.toString() : null);

            Double elLat = null, elLon = null;
            if (el.get("lat") != null && el.get("lon") != null) {
                elLat = toDouble(el.get("lat"));
                elLon = toDouble(el.get("lon"));
            } else if (el.get("center") != null) {
                Map<String, Object> center = (Map<String, Object>) el.get("center");
                elLat = toDouble(center.get("lat"));
                elLon = toDouble(center.get("lon"));
            }
            if (elLat == null || elLon == null) continue;

            s.setLatitude(elLat);
            s.setLongitude(elLon);

            s.setChargerType(tags != null
                    ? (String) tags.getOrDefault("charger:type", tags.getOrDefault("socket:type", ""))
                    : "");
            s.setRegistered(false);
            results.add(s);
        }
        return results;
    }

    private List<StationDto> overpassFallback(double lat, double lon, double radiusKm, Throwable ex) {
        return Collections.emptyList();
    }


    @CircuitBreaker(name = "geocoding", fallbackMethod = "geocodeFallback")
    public double[] resolveLatLonFromPincode(String pincode) {
        String url = UriComponentsBuilder.fromHttpUrl("https://nominatim.openstreetmap.org/search")
                .queryParam("format", "json")
                .queryParam("postalcode", pincode)
                .queryParam("countrycodes", "in")
                .queryParam("limit", 1)
                .toUriString();
        return callNominatim(url);
    }

    @CircuitBreaker(name = "geocoding", fallbackMethod = "geocodeFallback")
    public double[] resolveLatLonFromAddress(String address) {
        String url = UriComponentsBuilder.fromHttpUrl("https://nominatim.openstreetmap.org/search")
                .queryParam("format", "json")
                .queryParam("q", address)
                .queryParam("limit", 1)
                .toUriString();
        return callNominatim(url);
    }

    private double[] callNominatim(String url) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", USER_AGENT);
        headers.set("Accept", "application/json");

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity resp = restTemplate.exchange(url, HttpMethod.GET, entity, Object[].class);
        return extractLatLon((Object[]) resp.getBody());
    }

    private double[] extractLatLon(Object[] arr) {
        if (arr != null && arr.length > 0) {
            Map<String, Object> m = (Map<String, Object>) arr[0];
            return new double[]{Double.parseDouble((String) m.get("lat")), Double.parseDouble((String) m.get("lon"))};
        }
        return null;
    }

    private double[] geocodeFallback(String param, Throwable ex) {
        return null;
    }

    private Double toDouble(Object o) {
        if (o instanceof Number) return ((Number) o).doubleValue();
        try { return Double.parseDouble(String.valueOf(o)); } catch (Exception e) { return null; }
    }
}
