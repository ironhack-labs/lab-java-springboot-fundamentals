package Controllers;

import Models.Time;
import Service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.logging.Logger;

public class TimeController {

    Logger myLogger = Logger.getLogger("TimeController");
    private final TimeService timeService;

    // Constructor Injection
    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping("/time")
    public String getTime() {
        myLogger.info("Fetching current time... :D");
        return timeService.getCurrentTime();
    }

    @GetMapping("/date")
    public String getDate() {
        myLogger.info("Fetching current date... :D");
        return timeService.getCurrentDate();
    }

    @GetMapping("/day")
    public String getDay() {
        myLogger.info("Fetching current day of the week... :D");
        return timeService.getDayOfWeek();
    }

    @GetMapping("/all")
    public Time getAll() {
        myLogger.info("Generating full time report model! :D");
        return new Time(
                timeService.getCurrentTime(),
                timeService.getCurrentDate(),
                timeService.getDayOfWeek()
        );
    }
}
