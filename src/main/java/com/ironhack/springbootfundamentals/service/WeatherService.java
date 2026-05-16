package com.ironhack.springbootfundamentals.service;

import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();

    public int getCurrentTemperature() {
        return random.nextInt(51) - 10; // Rango entre -10 y 40
    }

    public String getWeatherCondition() {
        String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        return conditions[random.nextInt(conditions.length)];
    }

    public int getWindSpeed() {
        return random.nextInt(101); // Rango entre 0 y 100
    }

}

