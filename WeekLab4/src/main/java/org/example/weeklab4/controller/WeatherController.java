package org.example.weeklab4.controller;

import org.example.weeklab4.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public int getTemp() { return weatherService.getTemperature(); }

    @GetMapping("/condition")
    public String getCondition() { return weatherService.getCondition(); }

    @GetMapping("/wind")
    public int getWind() { return weatherService.getWindSpeed(); }

    @GetMapping("/all")
    public Map<String, Object> getAllWeather() {
        return Map.of(
                "temperature", weatherService.getTemperature(),
                "condition", weatherService.getCondition(),
                "windSpeed", weatherService.getWindSpeed()
        );
    }
}