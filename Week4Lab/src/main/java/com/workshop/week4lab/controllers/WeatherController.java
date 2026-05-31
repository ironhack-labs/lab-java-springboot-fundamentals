package com.workshop.week4lab.controllers;

import com.workshop.week4lab.services.WeatherService;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Component
@RequestMapping("/weather")
public class WeatherController {
    private WeatherService service;

    public WeatherController (WeatherService weatherService){
        this.service=weatherService;
    }
    @GetMapping("/temperature")
    public double temperature() {
        return this.service.getCurrentTemperature();
    }
    @GetMapping("/condition")
    public String condition() {
        return this.service.getWeatherCondition();
    }
    @GetMapping("/wind")
    public double wind() {
        return this.service.getWindSpeed();
    }
    @GetMapping("/all")
    public String all(){
        double temperature = this.service.getCurrentTemperature();
        String condition = this.service.getWeatherCondition();
        double wind = this.service.getWindSpeed();
        return "temperature is " + temperature + "."+"condition is "+ condition +"," + "wind speed is "+ wind +".";
    }
}
