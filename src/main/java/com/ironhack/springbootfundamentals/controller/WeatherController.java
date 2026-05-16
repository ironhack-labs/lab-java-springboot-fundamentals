package com.ironhack.springbootfundamentals.controller;

import com.ironhack.springbootfundamentals.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather/temperature")
    public Map<String, Object> getTemperature() {
        Map<String, Object> response = new HashMap<>();
        response.put("temperature", weatherService.getCurrentTemperature());
        response.put("unit", "Celsius");
        return response;
    }

    @GetMapping("/weather/condition")
    public Map<String, Object> getCondition() {
        Map<String, Object> response = new HashMap<>();
        response.put("condition", weatherService.getWeatherCondition());
        return response;
    }

    @GetMapping("/weather/wind")
    public Map<String, Object> getWindSpeed() {
        Map<String, Object> response = new HashMap<>();
        response.put("windSpeed", weatherService.getWindSpeed());
        response.put("unit", "km/h");
        return response;
    }

    @GetMapping("/weather/all")
    public Map<String, Object> getAllWeatherInfo() {
        Map<String, Object> response = new HashMap<>();
        response.put("temperature", weatherService.getCurrentTemperature());
        response.put("temperatureUnit", "Celsius");
        response.put("condition", weatherService.getWeatherCondition());
        response.put("windSpeed", weatherService.getWindSpeed());
        response.put("windSpeedUnit", "km/h");
        return response;
    }

}

