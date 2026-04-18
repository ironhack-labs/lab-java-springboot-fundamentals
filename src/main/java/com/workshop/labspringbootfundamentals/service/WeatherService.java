package com.workshop.labspringbootfundamentals.service;

import com.workshop.labspringbootfundamentals.model.Weather;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();

    private int temp = random.nextInt(-10, 41);
    private int condition = random.nextInt(0, 4);
    private int windSpeed = random.nextInt(0, 101);

    public int getTemperature() {
        return temp;
    }

    public String getCondition() {

        if (condition == 0) {
            return "Sunny";
        } else if (condition == 1) {
            return "Rainy";
        } else if (condition == 2) {
            return "Cloudy";
        } else {
            return "Windy";
        }
    }

    public int getWindSpeed() {
        return windSpeed;
    }

    public Weather getAll() {
        return new Weather(
                getTemperature(),
                getCondition(),
                getWindSpeed()
        );
    }
}