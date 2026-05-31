package com.ironhack.springbootfundamentals;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeController {

    private TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() {
        return timeService.getCurrentTime().toString();
    }

    @GetMapping("/date")
    public String getDate() {
        return timeService.getCurrentDate().toString();
    }

    @GetMapping("/day")
    public String getDay() {
        return timeService.getCurrentDay().toString();
    }

    @GetMapping("/all")
    public String getAllTimeInfo() {
        return "Time: " + timeService.getCurrentTime()
                + ", Date: " + timeService.getCurrentDate()
                + ", Day: " + timeService.getCurrentDay();
    }
}