package com.ironhacklab4.hellospring.controller;

import org.springframework.web.bind.annotation.*;
import com.ironhacklab4.hellospring.service.WeatherService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // Constructor Injection (BEST PRACTICE)
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public int getTemperature() {
        return weatherService.getTemperature();
    }

    @GetMapping("/condition")
    public String getCondition() {
        return weatherService.getCondition();
    }

    @GetMapping("/wind")
    public int getWindSpeed() {
        return weatherService.getWindSpeed();
    }

    @GetMapping("/all")
    public Map<String, Object> getAllWeather() {
        Map<String, Object> weatherData = new HashMap<>();
        weatherData.put("temperature", weatherService.getTemperature());
        weatherData.put("condition", weatherService.getCondition());
        weatherData.put("windSpeed", weatherService.getWindSpeed());
        return weatherData;
    }
}
