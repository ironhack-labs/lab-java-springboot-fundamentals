package com.ironhack.lab_3.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();

    // Current temperature (-10 to 40)
    public int getCurrentTemperature() {
        return random.nextInt(51) - 10; // -10 to 40
    }

    // Weather condition
    public String getWeatherCondition() {
        String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        return conditions[random.nextInt(conditions.length)];
    }

    // Wind speed (0 to 100)
    public int getWindSpeed() {
        return random.nextInt(101); // 0 to 100
    }
}