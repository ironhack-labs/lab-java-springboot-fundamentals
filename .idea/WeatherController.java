package com.ironhack.labweek4.controller;

import com.ironhack.labweek4.service.WeatherService;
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
    public double currentTemp(){
        return weatherService.currentTemp();
    }

    @GetMapping("/condition")
    public String currentConditions(){
        return weatherService.currentConditions();
    }

    @GetMapping("/wind")
    public int currentWindSpeed(){
        return weatherService.currentWindSpeed();
    }

    @GetMapping("/all")
    public String currentWeather(){
        return weatherService.currentWeather();
    }

}
