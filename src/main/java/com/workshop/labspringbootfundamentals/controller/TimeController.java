package com.workshop.labspringbootfundamentals.controller;

import com.workshop.labspringbootfundamentals.model.Time;
import com.workshop.labspringbootfundamentals.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() {
        return timeService.getTime();
    }

    @GetMapping("/date")
    public String getDate() {
        return timeService.getDate();
    }

    @GetMapping("/day")
    public String getDay() {
        return timeService.getCurrentDayOfWeek();
    }

    @GetMapping("/all")
    public String getAll() {
        return timeService.getTime() + timeService.getDate() + timeService.getCurrentDayOfWeek();
    }
    }