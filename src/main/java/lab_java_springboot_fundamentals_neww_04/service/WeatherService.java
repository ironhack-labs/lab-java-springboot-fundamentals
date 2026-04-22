package lab_java_springboot_fundamentals_neww_04.service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {

    private final Random random = new Random();
    private final String[] weatherConditions = {"Sunny", "Rainy", "Cloudy", "Windy"};

    public int getCurrentTemperature() {
        return random.nextInt(51) - 10;
    }

    public String getWeatherCondition() {
        return weatherConditions[random.nextInt(weatherConditions.length)];
    }

    public int getWindSpeed() {
        return random.nextInt(101);
    }
}