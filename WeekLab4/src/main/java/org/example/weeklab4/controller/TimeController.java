package org.example.weeklab4.controller;

import org.example.weeklab4.service.TimeService;
import org.springframework.web.bind.annotation.*;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() { return timeService.getCurrentTime(); }

    @GetMapping("/date")
    public String getDate() { return timeService.getCurrentDate(); }

    @GetMapping("/day")
    public String getDay() { return timeService.getDayOfWeek(); }

    @GetMapping("/all")
    public Map<String, String> getAllTime() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("time", timeService.getCurrentTime());
        response.put("date", timeService.getCurrentDate());
        response.put("day", timeService.getDayOfWeek());
        return response;
    }
}