package com.example.demo.controller;

import com.example.demo.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public String temperature() {
        return "Current temperature: " + weatherService.getCurrentTemperature() + "°C";
    }

    @GetMapping("/condition")
    public String condition(){
        return "Current condition " + weatherService.getWeatherCondition();
    }

    @GetMapping("/wind)")
    public String wind(){
        return "Current wind speed: " + weatherService.getWindSpeed() + "km/h";
    }

    @GetMapping("/all")
    public Map<String, Object> getAllWeather(){
        Map<String, Object> weatherData = new HashMap<>();
        weatherData.put("temperature", weatherService.getCurrentTemperature());
        weatherData.put("condition", weatherService.getWeatherCondition());
        weatherData.put("windSpeed", weatherService.getWindSpeed());
        return weatherData;
    }
}



