package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.model.WeatherAll;
import com.ironhack.labjavaspringbootfundamentalssolutions.service.WeatherService;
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

    @GetMapping("/temp")
    public int getTemp() {
        return weatherService.getTemp();
    }

    @GetMapping("/con")
    public String getweatherCond() {
        return weatherService.getweatherCond();
    }

    @GetMapping("/wind")
    public int getwind() {
        return weatherService.getWindSpeed() ;
    }

    @GetMapping("/all")
    public WeatherAll allWeather() {
        int wind = weatherService.getWindSpeed();
        int temp =weatherService.getTemp();
        String con=  weatherService.getweatherCond();
       WeatherAll allWeather= new WeatherAll(temp,con,wind);
        return allWeather;
    }
}
