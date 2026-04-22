package lab_java_springboot_fundamentals_neww_04.controller;

import lab_java_springboot_fundamentals_neww_04.dto.TimeResponse;
import lab_java_springboot_fundamentals_neww_04.service.TimeService;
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
        return timeService.getCurrentTime().toString();
    }

    @GetMapping("/date")
    public String getDate() {
        return timeService.getCurrentDate().toString();
    }

    @GetMapping("/day")
    public String getDay() {
        return timeService.getCurrentDay();
    }

    @GetMapping("/all")
    public TimeResponse getAllTime() {
        return new TimeResponse(
                timeService.getCurrentTime(),
                timeService.getCurrentDate(),
                timeService.getCurrentDay()
        );
    }
}