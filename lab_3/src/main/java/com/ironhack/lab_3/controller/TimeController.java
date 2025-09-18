package com.ironhack.lab_3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ironhack.lab_3.service.TimeService;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    // 1. Current time
    @GetMapping("/time")
    public String getTime() {
        return "Current time: " + timeService.getCurrentTime();
    }

    // 2. Current date
    @GetMapping("/date")
    public String getDate() {
        return "Current date: " + timeService.getCurrentDate();
    }

    // 3. Current day of the week
    @GetMapping("/day")
    public String getDay() {
        return "Current day: " + timeService.getCurrentDay();
    }

    // 4. All time info
    @GetMapping("/all")
    public Map<String, String> getAll() {
        Map<String, String> response = new HashMap<>();
        response.put("time", timeService.getCurrentTime());
        response.put("date", timeService.getCurrentDate());
        response.put("day", timeService.getCurrentDay());
        return response;
    }
}
