package com.ironhack.springbootfundamentals.controller;

import com.ironhack.springbootfundamentals.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public Map<String, String> getTime() {
        Map<String, String> response = new HashMap<>();
        response.put("time", timeService.getCurrentTime());
        return response;
    }

    @GetMapping("/date")
    public Map<String, String> getDate() {
        Map<String, String> response = new HashMap<>();
        response.put("date", timeService.getCurrentDate());
        return response;
    }

    @GetMapping("/day")
    public Map<String, String> getDay() {
        Map<String, String> response = new HashMap<>();
        response.put("day", timeService.getCurrentDayOfWeek());
        return response;
    }

    @GetMapping("/all")
    public Map<String, String> getAllTimeInfo() {
        Map<String, String> response = new HashMap<>();
        response.put("time", timeService.getCurrentTime());
        response.put("date", timeService.getCurrentDate());
        response.put("day", timeService.getCurrentDayOfWeek());
        return response;
    }

}

