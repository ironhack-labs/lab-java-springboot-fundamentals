package com.ironhack.labjavaspringbootfundamentalssolutions.service;

import org.springframework.stereotype.Service;

import java.util.Random;
@Service
public class WeatherService {
    private Random random= new Random();

    public int getTemp(){
        return random.nextInt(51)-10;
    }

    private Random random1= new Random();
    String[] weatherCond= {"Sunny" , "Rainy", "Cloudy","Windy"};
    public String getweatherCond(){
        int index= random1.nextInt(weatherCond.length);
        return weatherCond[index];
    }
    private Random random2= new Random();
    public int getWindSpeed(){
        return random2.nextInt(101);
    }
}
