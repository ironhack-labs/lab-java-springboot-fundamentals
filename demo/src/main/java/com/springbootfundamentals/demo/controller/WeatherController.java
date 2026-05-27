package com.springbootfundamentals.demo.controller;

import com.springbootfundamentals.demo.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public String getTemperature() {
        return "Current temperature: " + weatherService.getCurrentTemperature() + "°C";
    }

    @GetMapping("/condition")
    public String getCondition() {
        return "Current condition: " + weatherService.getWeatherCondition();
    }

    @GetMapping("/wind")
    public String getWindSpeed() {
        return "Current wind speed: " + weatherService.getWindSpeed() + " km/h";
    }

    @GetMapping("/all")
    public String getAllWeather() {
        return "Temperature: " + weatherService.getCurrentTemperature() + "°C" +
               " | Condition: " + weatherService.getWeatherCondition() +
               " | Wind Speed: " + weatherService.getWindSpeed() + " km/h";
    }
}