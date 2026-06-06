package com.example.weather.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final RestClient rest;

    public WeatherController(RestClient rest) {
        this.rest = rest;
    }

    @GetMapping("/current")
    public ResponseEntity<?> current(@RequestParam double lat, @RequestParam double lon) {
        try {
            String path = String.format("/v1/forecast?latitude=%s&longitude=%s&current_weather=true", lat, lon);
            String body = rest.get().uri(path).retrieve().body(String.class);
            return ResponseEntity.ok(body);
        } catch (Exception ex) {
            return ResponseEntity.status(502).body(Map.of(
                    "error", "Upstream weather API failed",
                    "detail", ex.getMessage()
            ));
        }
    }
}
