package com.example.WeatherClock;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeController {


    @GetMapping("/time/current")
        public String getCurrentTime () {
        return TimeService.getCurrentTime();
        }

        @GetMapping("/time/date")
        public String getCurrentDate () {
            return TimeService.getCurrentDate();
        }
        @GetMapping("/time/dayOfWeek")
        public String getCurrentDayOfTheWeek () {
            return TimeService.getCurrentDayOfTheWeek();
        }

        @GetMapping("/time/all")
        public String getAllTimeInfo () {
            return "The current time is : " + TimeService.getCurrentTime() + " " +
                    "We are the " + TimeService.getCurrentDate() + " " +
                    "And we are " + TimeService.getCurrentDayOfTheWeek();
        }
        @GetMapping("/time/weather")
    public String triggerError() {
            throw new IllegalArgumentException("There is no time info available.");
        }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body("A bad request exception occurred: " + ex.getMessage());
    }


}
