package com.ironhack.labjavaspringbootfundamentalssolutions.controller;

import com.ironhack.labjavaspringbootfundamentalssolutions.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Time;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

@RestController
public class TimeController {
    private final TimeService timeService;

    public TimeController(TimeService timeService){

        this.timeService=timeService;
    }
    @GetMapping("/time")
    public LocalTime getCurrentTime(){
        return timeService.getTime();
    }
    @GetMapping("/date")
    public LocalDate getCurrentDate(){
        return timeService.getDate();
    }
    @GetMapping("/dayoftheweek")
        public DayOfWeek getCurrentDayOfTheWeek(){
            return timeService.getDayOfTheWeek();
        }
    }
