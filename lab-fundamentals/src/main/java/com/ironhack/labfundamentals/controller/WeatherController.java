package com.ironhack.labfundamentals.controller;

import com.ironhack.labfundamentals.model.WeatherReport;
import com.ironhack.labfundamentals.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/weather")
@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

   @GetMapping("/temperature")
    public int getTemperature() {
        return weatherService.getTemperature();
   }

   @GetMapping("/condition")
    public String getCondition() {
        return weatherService.getCondition();
   }

   @GetMapping("/wind")
    public int getWind() {
        return weatherService.getWindSpeed();
   }

   @GetMapping("/all")
    public WeatherReport getAll() {
        return new WeatherReport(
                weatherService.getTemperature(),
                weatherService.getCondition(),
                weatherService.getWindSpeed()
        );
   }

}
