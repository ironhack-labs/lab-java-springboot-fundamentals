package com.ironhack.lab.controller;

import com.ironhack.lab.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * WeatherController — Exposes weather endpoints using WeatherService.
 * Uses constructor injection (no @Autowired).
 * Task 4 of the lab.
 */
@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // Constructor injection
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    /**
     * GET /weather/temperature
     * Returns the current simulated temperature.
     */
    @GetMapping("/temperature")
    public String getTemperature() {
        return "Current temperature: " + weatherService.getCurrentTemperature() + "°C";
    }

    /**
     * GET /weather/condition
     * Returns the current simulated weather condition.
     */
    @GetMapping("/condition")
    public String getCondition() {
        return "Current condition: " + weatherService.getWeatherCondition();
    }

    /**
     * GET /weather/wind
     * Returns the current simulated wind speed.
     */
    @GetMapping("/wind")
    public String getWind() {
        return "Current wind speed: " + weatherService.getWindSpeed() + " km/h";
    }

    /**
     * GET /weather/all
     * Returns all weather information in a single response.
     */
    @GetMapping("/all")
    public String getAll() {
        return "Temperature: " + weatherService.getCurrentTemperature() + "°C | " +
                "Condition: " + weatherService.getWeatherCondition() + " | " +
                "Wind: " + weatherService.getWindSpeed() + " km/h";
    }
}
