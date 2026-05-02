package com.example.greetingcontroller.GreetingController;

import com.example.greetingcontroller.WeatherService.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    // Constructor Injection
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
    public Map<String, Object> getAllWeather() {
        return Map.of(
                "temperature", weatherService.getCurrentTemperature(),
                "condition", weatherService.getWeatherCondition(),
                "windSpeed", weatherService.getWindSpeed()
        );
    }
}