package com.ironhack.lab.service;

import org.springframework.stereotype.Service;
import java.util.Random;

/**
 * WeatherService — Simulates weather data using random values.
 * Task 3 of the lab.
 */
@Service
public class WeatherService {

    private final Random random = new Random();

    /**
     * Returns a simulated temperature between -10 and 40 degrees.
     */
    public int getCurrentTemperature() {
        return random.nextInt(51) - 10; // range: -10 to 40
    }

    /**
     * Returns a randomly selected weather condition.
     */
    public String getWeatherCondition() {
        String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        return conditions[random.nextInt(conditions.length)];
    }

    /**
     * Returns a simulated wind speed between 0 and 100 km/h.
     */
    public int getWindSpeed() {
        return random.nextInt(101); // range: 0 to 100
    }
}
