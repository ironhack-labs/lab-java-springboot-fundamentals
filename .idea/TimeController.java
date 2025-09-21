package com.ironhack.labweek4.controller;

import com.ironhack.labweek4.service.TimeService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalTime;
import java.time.LocalDate;

@RestController
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public LocalTime time(){
        return timeService.time();
    }

    @GetMapping("/date")
    public LocalDate date(){
        return timeService.date();
    }

    @GetMapping("/day")
    public String day(){
        return timeService.day();
    }

    @GetMapping("/all")
    public String todayAndNow(){
        return timeService.todayAndNow();
    }
}
