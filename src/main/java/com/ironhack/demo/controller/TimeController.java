package com.ironhack.demo.controller;

import com.ironhack.demo.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

/**
 * Controlador que expone los datos del TimeService.
 * Usa inyección por constructor (requisito del lab).
 */
@RestController
@RequestMapping("/time") // Ruta base para todos los endpoints de este controlador
public class TimeController {

    private final TimeService timeService;

    // Inyección por constructor (Best Practice)
    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    // Endpoint: /time
    @GetMapping
    public String getTime() {
        return timeService.getCurrentTime();
    }

    // Endpoint: /time/date
    @GetMapping("/date")
    public String getDate() {
        return timeService.getCurrentDate();
    }

    // Endpoint: /time/day
    @GetMapping("/day")
    public String getDay() {
        return timeService.getCurrentDayOfWeek();
    }

    // Endpoint: /time/all (devuelve todo en un JSON)
    @GetMapping("/all")
    public Map<String, String> getAll() {
        return Map.of(
                "time", timeService.getCurrentTime(),
                "date", timeService.getCurrentDate(),
                "dayOfWeek", timeService.getCurrentDayOfWeek()
        );
    }
}
