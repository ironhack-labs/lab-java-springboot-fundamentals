package com.workshop.week4lab.services;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {
 public double getCurrentTemperature(){

     Random r = new Random();
     double rangeMin= -10;
     double rangeMax= 40;
     double randomValue = rangeMin + (rangeMax - rangeMin) * r.nextDouble();
     return randomValue;
 }

 public String getWeatherCondition(){

     String[] array = {"Sunny", "Rainy", "Cloudy", "Windy"};
     int rnd = new Random().nextInt(array.length);
     return array[rnd];
 }
    public double getWindSpeed (){

        Random r = new Random();
        double rangeMin= 0;
        double rangeMax= 100;
        double randomValue = rangeMin + (rangeMax - rangeMin) * r.nextDouble();
        return randomValue;
    }



}
