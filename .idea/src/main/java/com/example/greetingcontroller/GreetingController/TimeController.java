package com.example.greetingcontroller.GreetingController;

import com.example.greetingcontroller.TimeService.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/time-info") // Opzionale: aggiunge un prefisso per non andare in conflitto con altri controller
public class TimeController {

    private final TimeService timeService;

    // Constructor Injection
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
        return timeService.getDayOfWeek();
    }

    @GetMapping("/all")
    public Map<String, String> getAllTimeInfo() {
        return Map.of(
                "time", timeService.getCurrentTime(),
                "date", timeService.getCurrentDate(),
                "dayOfWeek", timeService.getDayOfWeek()
        );
    }
}