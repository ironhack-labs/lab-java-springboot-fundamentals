package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.model.Weather;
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

    //Methods
    @GetMapping("/temperature")
    public String getCurrentTemperature() {
        Weather weather = weatherService.getRandomWeatherAll();
        return "The current temperature is: "+ weather.getCurrentTemperature();
    }

    @GetMapping("/condition")
    public String getWeatherCondition() {
        Weather weather = weatherService.getRandomWeatherAll();
        return "The weather is: "+ weather.getWeatherCondition();
    }

    @GetMapping("/wind")
    public String getWindSpeed() {
        Weather weather = weatherService.getRandomWeatherAll();
        return "The speed of the wind is: "+ weather.getWindSpeed();
    }

    @GetMapping("/all")
    public String getRandomWeatherAll() {
        Weather weather = weatherService.getRandomWeatherAll();
        return weather.toString();
    }
}
