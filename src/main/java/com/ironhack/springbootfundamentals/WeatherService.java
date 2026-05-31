package com.ironhack.springbootfundamentals;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {

    private Random random = new Random();

    public int getCurrentTemperature() {
        return random.nextInt(51) - 10;
    }

    public String getWeatherCondition() {
        String[] conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        int index = random.nextInt(conditions.length);
        return conditions[index];
    }

    public int getWindSpeed() {
        return random.nextInt(101);
    }
}