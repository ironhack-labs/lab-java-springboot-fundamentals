package com.ironhack.lab_3.controller;
import com.ironhack.lab_3.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // ✅ Constructor injection
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    // 1. Current temperature
    @GetMapping("/temperature")
    public String getTemperature() {
        return "Current temperature: " + weatherService.getCurrentTemperature() + "°C";
    }

    // 2. Weather condition
    @GetMapping("/condition")
    public String getCondition() {
        return "Current condition: " + weatherService.getWeatherCondition();
    }

    // 3. Wind speed
    @GetMapping("/wind")
    public String getWind() {
        return "Wind speed: " + weatherService.getWindSpeed() + " km/h";
    }

    // 4. All weather info
    @GetMapping("/all")
    public Map<String, Object> getAllWeather() {
        Map<String, Object> weatherData = new HashMap<>();
        weatherData.put("temperature", weatherService.getCurrentTemperature() + "°C");
        weatherData.put("condition", weatherService.getWeatherCondition());
        weatherData.put("windSpeed", weatherService.getWindSpeed() + " km/h");
        return weatherData;
    }
}
