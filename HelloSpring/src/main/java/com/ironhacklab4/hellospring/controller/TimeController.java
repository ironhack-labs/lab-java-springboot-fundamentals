package com.ironhacklab4.hellospring.controller;

import com.ironhacklab4.hellospring.service.TimeService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class TimeController {

    private final TimeService timeService;

    // Constructor Injection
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
    public Map<String, String> getAllTimeInfo() {
        Map<String, String> timeData = new HashMap<>();
        timeData.put("time", timeService.getCurrentTime().toString());
        timeData.put("date", timeService.getCurrentDate().toString());
        timeData.put("day", timeService.getCurrentDay().toString());
        return timeData;
    }
}