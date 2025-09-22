package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.model.TimeAll;
import com.ironhack.labjavaspringbootfundamentalssolutions.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Time;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
@RequestMapping("/time")
@RestController
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService){

        this.timeService=timeService;
    }
    @GetMapping("/current")
    public LocalTime getCurrentTime(){
        return timeService.getTime();
    }
    @GetMapping("/date")
    public LocalDate getCurrentDate(){
        return timeService.getDate();
    }
    @GetMapping("/day")
        public DayOfWeek getCurrentDayOfTheWeek(){
            return timeService.getDayOfTheWeek();
        }
        @GetMapping("/all")
    public TimeAll getAll(){
        LocalTime time = timeService.getTime();
        LocalDate date = timeService.getDate();
        DayOfWeek day = timeService.getDayOfTheWeek();
        TimeAll timeInfo = new TimeAll(time,date,day);
        return timeInfo;
    }
    }
