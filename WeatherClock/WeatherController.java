package com.example.WeatherClock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
 @RestController
public class WeatherController {


     private final WeatherService weatherService;

     @Autowired
     public WeatherController(WeatherService weatherService) {
         this.weatherService = weatherService;
     }

         @GetMapping("/weather/temperature")
         public String getTemperature () {
             return WeatherService.getTemperature();
         }

         @GetMapping("/weather/condition")
         public String getWeatherCondition () {
             WeatherService weatherService = new WeatherService();
             return weatherService.getWeatherCondition();
         }

         @GetMapping("/weather/wind")
         public String getWindSpeed () {
             WeatherService weatherService = new WeatherService();
             return weatherService.getWindSpeed();
         }

         @GetMapping("weather/all")
         public String getAllWeather () {
             WeatherService weatherService = new WeatherService();
             return WeatherService.getTemperature() + " " +
                     weatherService.getWeatherCondition() + " " +
                     weatherService.getWindSpeed();
         }
     @GetMapping("/weather/Time")
     public String triggerError() {
         throw new IllegalArgumentException("There is no time info available.");
     }
     @ExceptionHandler(IllegalArgumentException.class)
     public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
         return ResponseEntity.badRequest().body("A bad request occurred: " + ex.getMessage());
     }

 }
