package com.ironhack.labweek4.service;

import com.ironhack.labweek4.enums.WeatherCondition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Random;

@Service
public class WeatherService {

    public int currentTemp(){
        return new Random().nextInt(-10, 41);
    }

    public String currentConditions(){
        WeatherCondition[] conditions = WeatherCondition.values();
        int randomIndex = new Random().nextInt(conditions.length);

        //converting the enum instance to string with .name()
        return conditions[randomIndex].name();
    }

    public int currentWindSpeed (){
        return new Random().nextInt(0, 101);
    }

    public String currentWeather(){
        return "Temperature: " + currentTemp()
                + " , Conditions: " + currentConditions()
                + " , Wind Speed: " + currentWindSpeed();
    }

}
