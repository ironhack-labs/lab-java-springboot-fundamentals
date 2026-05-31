package com.ironhack.springbootfundamentals;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather/temperature")
    public int getTemperature() {
        return weatherService.getCurrentTemperature();
    }

    @GetMapping("/weather/condition")
    public String getCondition() {
        return weatherService.getWeatherCondition();
    }

    @GetMapping("/weather/wind")
    public int getWind() {
        return weatherService.getWindSpeed();
    }

    @GetMapping("/weather/all")
    public String getAllWeather() {
        return "Temperature: " + weatherService.getCurrentTemperature()
                + ", Condition: " + weatherService.getWeatherCondition()
                + ", Wind speed: " + weatherService.getWindSpeed();
    }
}