package com.ironhack.labjavaspringbootfundamentalssolutions.service;

import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TimeService {

    public String getCurrentTime(){
        LocalTime time = LocalTime.now();
        return "The current time is: " + time;
    }

    public String getCurrentDate(){
        LocalDate date = LocalDate.now();
        return "The current date is: " + date;
    }

    public String getCurrentDay(){
        DayOfWeek day = LocalDate.now().getDayOfWeek();
        return "The current day of the week is: " + day;
    }

    public String getCurrentAll(){
        LocalTime time = LocalTime.now();
        LocalDate date = LocalDate.now();
        DayOfWeek day = LocalDate.now().getDayOfWeek();
        return "The current time is: " + time + "\n"+
                "The current date is: " + date + "\n"+
                "The current day of the week is: " + day;
    }

}

