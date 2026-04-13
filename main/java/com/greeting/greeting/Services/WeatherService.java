package com.greeting.greeting.Services;

import com.greeting.greeting.Models.WeatherCondition;
import org.springframework.stereotype.Service;

import java.util.Random;

//Create a WeatherService class that has methods to:
//
//Get current temperature (simulate with random number between -10 and 40)
//Get weather condition (randomly return: "Sunny", "Rainy", "Cloudy", "Windy")
//Get wind speed (simulate with random number between 0 and 100)

@Service
public class WeatherService {

    public int getTemperature() {
        return new Random().nextInt(-10, 41);
    }

    public WeatherCondition getWeatherCondition() {
        WeatherCondition[] values = WeatherCondition.values();
        return values[new Random().nextInt(values.length)];
    }

    public int getWindSpeed() {
        return new Random().nextInt(0, 100);
    }

    public String getEverything() {
        return "Currently the temparature is " + getTemperature() +
                " with condition being " + getWeatherCondition() +
                " and the wind speed is " + getWindSpeed();
    }
}


