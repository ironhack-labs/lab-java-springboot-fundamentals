package com.ironhack.labweek4.service;

import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.LocalDate;

@Service
public class TimeService {

    public LocalTime time(){
        return LocalTime.now();
    }

    public LocalDate date(){
        return LocalDate.now();
    }

    public String day(){
        return LocalDate.now().getDayOfWeek().name();
    }

    public String todayAndNow(){
        return "Today is " + day()
        + ", " + date() + " and current time is: " + time();
    }
}
