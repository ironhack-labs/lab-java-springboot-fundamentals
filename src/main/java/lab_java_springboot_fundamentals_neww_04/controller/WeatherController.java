package lab_java_springboot_fundamentals_neww_04.controller;

import lab_java_springboot_fundamentals_neww_04.dto.WeatherResponse;
import lab_java_springboot_fundamentals_neww_04.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather/temperature")
    public int getTemperature() {
        return weatherService.getCurrentTemperature();
    }

    @GetMapping("/weather/condition")
    public String getCondition() {
        return weatherService.getWeatherCondition();
    }

    @GetMapping("/weather/wind")
    public int getWindSpeed() {
        return weatherService.getWindSpeed();
    }

    @GetMapping("/weather/all")
    public WeatherResponse getAllWeather() {
        return new WeatherResponse(
                weatherService.getCurrentTemperature(),
                weatherService.getWeatherCondition(),
                weatherService.getWindSpeed()
        );
    }
}