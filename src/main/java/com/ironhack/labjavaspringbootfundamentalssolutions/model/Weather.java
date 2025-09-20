package com.ironhack.labjavaspringbootfundamentalssolutions.model;

import com.ironhack.labjavaspringbootfundamentalssolutions.enums.WeatherCondition;

public class Weather {
    private Double currentTemperature;
    private WeatherCondition weatherCondition;
    private Double windSpeed;

    //Getters
    public Double getCurrentTemperature() {
        return currentTemperature;
    }

    public WeatherCondition getWeatherCondition() {
        return weatherCondition;
    }

    public Double getWindSpeed() {
        return windSpeed;
    }

    //Setters
    public void setCurrentTemperature(Double currentTemperature) {
        this.currentTemperature = currentTemperature;
    }

    public void setWeatherCondition(WeatherCondition weatherCondition) {
        this.weatherCondition = weatherCondition;
    }

    public void setWindSpeed(Double windSpeed) {
        this.windSpeed = windSpeed;
    }

    @Override
    public String toString(){
        return "The current temperature is: " + currentTemperature + "\n" +
                "The weather is: " + weatherCondition + "\n" +
                "The speed of the wind is: " + windSpeed;}

    //Constructor Empty
    public Weather(){
    }

    //Constructor All
    public Weather(Double currentTemperature,WeatherCondition weatherCondition,Double windSpeed){
        this.currentTemperature =currentTemperature;
        this.weatherCondition=weatherCondition;
        this.windSpeed =windSpeed;
    }
}


