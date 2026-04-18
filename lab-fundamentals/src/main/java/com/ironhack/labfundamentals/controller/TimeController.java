package com.ironhack.labfundamentals.controller;

import com.ironhack.labfundamentals.model.TimeResponse;
import com.ironhack.labfundamentals.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {

        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() {
        return timeService.getCurrentTime();
    }

    @GetMapping("/date")
    public String getDate() {
        return timeService.getCurrentDate();
    }
    @GetMapping("/day")
    public String getDay() {
        return timeService.getCurrentDayOfWeek();
    }

    @GetMapping("/all")
    public TimeResponse getAll() {
        return new TimeResponse(
                timeService.getCurrentTime(),
                timeService.getCurrentDate(),
                timeService.getCurrentDayOfWeek()
        );
    }

}
