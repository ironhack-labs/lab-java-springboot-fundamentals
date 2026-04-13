package com.greeting.greeting.Controllers;

import com.greeting.greeting.Services.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

//Create a TimeController class that uses constructor injection to receive the TimeService and has endpoints to:
//

// time - Returns current time
// date - Returns current date
// day - Returns current day of the week
// all - Returns all time information in a single response

@RestController
public class TimeController {

    public final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }


    @GetMapping("/calendar/time")
    public String time() {
        Logger myLogger = Logger.getLogger("Timecontroller time");
        myLogger.info("Getting the current time!");

        return "Current time of your location is: " + timeService.getCurrentTime();

    }

    @GetMapping("/calendar/date")
    public String date() {
        Logger myLogger = Logger.getLogger("Timecontroller date");
        myLogger.info("Getting the current date!");

        return "Current date of your location is: " + timeService.getCurrentDate();

    }

    @GetMapping("/calendar/day")
    public String day() {
        Logger myLogger = Logger.getLogger("Timecontroller day");
        myLogger.info("Getting the current time!");

        return "Current day of your location is: " + timeService.getCurrentDay();

    }

    @GetMapping("/calendar/all")
    public String all() {
        Logger myLogger = Logger.getLogger("Timecontroller all");
        myLogger.info("Getting all the time data!");

        return timeService.getCurrentAll();

    }


}
