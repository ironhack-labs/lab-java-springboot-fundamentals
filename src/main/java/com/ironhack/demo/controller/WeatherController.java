package com.ironhack.demo.controller;

import com.ironhack.demo.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

/**
 * Controlador que expone los datos del WeatherService.
 * Usa inyección por constructor (requisito del lab).
 */
@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public double getTemperature() {
        return weatherService.getTemperature();
    }

    @GetMapping("/condition")
    public String getCondition() {
        return weatherService.getCondition();
    }

    @GetMapping("/wind")
    public double getWindSpeed() {
        return weatherService.getWindSpeed();
    }

    @GetMapping("/all")
    public Map<String, Object> getAllWeather() {
        return Map.of(
                "temperature", weatherService.getTemperature(),
                "condition", weatherService.getCondition(),
                "windSpeed", weatherService.getWindSpeed()
        );
    }
}
