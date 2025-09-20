package com.example.demo.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random ();
    private final String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy", };

    public int getCurrentTemperature() {
        return random.nextInt(50) - 10;
    }

    public String getWeatherCondition() {
        int index = random.nextInt(conditions.length);
        return conditions[index];
    }

    public int getWindSpeed() {
        return random.nextInt(102);
    }

}







