package com.ironhack.labjavaspringbootfundamentalssolutions.service;

import com.ironhack.labjavaspringbootfundamentalssolutions.enums.WeatherCondition;
import com.ironhack.labjavaspringbootfundamentalssolutions.model.Weather;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    // We declare them outside if we dont want change for every refresh!!
    //____________________________________________________________________
    //WeatherCondition[] conditions = WeatherCondition.values();
    //WeatherCondition condition = conditions[(int)(Math.random() * conditions.length)];


    public Weather getRandomWeatherAll() {
        double currentTemperature = -10 + Math.random() * 50;
        double windSpeed = 0 + Math.random() * 100;

        WeatherCondition[] conditions = WeatherCondition.values();
        WeatherCondition condition = conditions[(int)(Math.random() * conditions.length)];

        Weather weather = new Weather(
                currentTemperature,
                condition,
                windSpeed
        );
        return weather;
    }
}
