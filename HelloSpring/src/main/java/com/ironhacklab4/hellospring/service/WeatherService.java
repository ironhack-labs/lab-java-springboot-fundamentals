package com.ironhacklab4.hellospring.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();

    // Simulates temperature between -10 and 40
    public int getTemperature() {
        return random.nextInt(51) - 10;
    }

    // Random weather condition
    public String getCondition() {
        String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        return conditions[random.nextInt(conditions.length)];
    }

    // Simulates wind speed between 0 and 100
    public int getWindSpeed() {
        return random.nextInt(101);
    }
}
