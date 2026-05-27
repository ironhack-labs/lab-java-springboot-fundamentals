package com.springbootfundamentals.demo.controller;

import com.springbootfundamentals.demo.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() {
        return "Current time: " + timeService.getCurrentTime();
    }

    @GetMapping("/date")
    public String getDate() {
        return "Current date: " + timeService.getCurrentDate();
    }

    @GetMapping("/day")
    public String getDay() {
        return "Current day: " + timeService.getCurrentDay();
    }

    @GetMapping("/all")
    public String getAll() {
        return "Time: " + timeService.getCurrentTime() +
               " | Date: " + timeService.getCurrentDate() +
               " | Day: " + timeService.getCurrentDay();
    }
}