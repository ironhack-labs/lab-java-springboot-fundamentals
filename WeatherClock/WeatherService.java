package com.example.WeatherClock;

import org.springframework.web.bind.annotation.RestController;

@RestController
    public class WeatherService {
        public static String getTemperature() {
            int minTemp = -40;
            int maxTemp = -10;
            int temp = (int) (Math.random() * (maxTemp - minTemp + 1)) + minTemp;
            return "The temperature is " + temp + " degrees.";

        }

        public String getWeatherCondition() {
            String[] conditions = {"Sunny", "Cloudy", "Rainy", "Windy"};
            int index = (int) (Math.random() * conditions.length);
            return "The weather condition is " + conditions[index] + ".";
        }


        public String getWindSpeed() {
            int minSpeed = 0;
            int maxSpeed = 100;
            int speed = (int) (Math.random() * (maxSpeed - minSpeed + 1)) + minSpeed;
            return "The wind speed is " + speed + " km/h.";

        }

    }



