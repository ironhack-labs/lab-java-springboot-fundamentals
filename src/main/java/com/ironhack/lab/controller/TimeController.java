package com.ironhack.lab.controller;

import com.ironhack.lab.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * TimeController — Exposes time endpoints using TimeService.
 * Uses constructor injection (no @Autowired).
 * Task 6 of the lab.
 */
@RestController
public class TimeController {

    private final TimeService timeService;

    // Constructor injection
    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    /**
     * GET /time
     * Returns the current time.
     */
    @GetMapping("/time")
    public String getTime() {
        return "Current time: " + timeService.getCurrentTime();
    }

    /**
     * GET /date
     * Returns the current date.
     */
    @GetMapping("/date")
    public String getDate() {
        return "Current date: " + timeService.getCurrentDate();
    }

    /**
     * GET /day
     * Returns the current day of the week.
     */
    @GetMapping("/day")
    public String getDay() {
        return "Current day: " + timeService.getCurrentDayOfWeek();
    }

    /**
     * GET /all
     * Returns all time information in a single response.
     */
    @GetMapping("/all")
    public String getAll() {
        return "Time: " + timeService.getCurrentTime() + " | " +
                "Date: " + timeService.getCurrentDate() + " | " +
                "Day: " + timeService.getCurrentDayOfWeek();
    }
}
