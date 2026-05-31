package com.workshop.week4lab.services;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TimeService {
    public String getTime() {
        LocalTime now = LocalTime.now();
        return now.getHour() + ":" + now.getMinute();
    }
    public String getDate() {
        LocalDate today = LocalDate.now();
        return today.getDayOfMonth() + "/"+ today.getMonthValue()+"/"+ today.getYear();
    }
    public String getWeekDay(){
        LocalDate today = LocalDate.now();
        return today.getDayOfWeek().name();
    }


}
