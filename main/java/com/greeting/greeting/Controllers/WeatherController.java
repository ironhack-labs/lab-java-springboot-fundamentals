package com.greeting.greeting.Controllers;


import com.greeting.greeting.Models.WeatherCondition;
import com.greeting.greeting.Services.WeatherService;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

//Create a WeatherController class that uses constructor injection to receive the WeatherService and has endpoints to:
//

// weather/temperature - Returns current temperature
// weather/condition - Returns current weather condition
// weather/wind - Returns current wind speed
// weather/all - Returns all weather information in a single response

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather/temperature")
    public String getTemperature() {
        Logger myLogger = Logger.getLogger("WeatherController temp");
        myLogger.info("Displaying temperature");
        int temp = weatherService.getTemperature();
        return "Current weather temperature is " + temp;

    }

    @GetMapping("/weather/condition")
    public String getCondition() {
        Logger myLogger = Logger.getLogger("WeatherController Condition");
        myLogger.info("Displaying Condition");
        WeatherCondition condition = weatherService.getWeatherCondition();
        return "Current weather condition is " + condition;

    }

    @GetMapping("/weather/wind")
    public String getWind() {
        Logger myLogger = Logger.getLogger("WeatherController wind");
        myLogger.info("Displaying wind");
        int wind = weatherService.getWindSpeed();
        return "Current wind speed is " + wind + " km/h";

    }

    @GetMapping("/weather/all")
    public String getAll() {
        Logger myLogger = Logger.getLogger("WeatherController everything");
        myLogger.info("Displaying everything");

        return weatherService.getEverything();

    }


}
