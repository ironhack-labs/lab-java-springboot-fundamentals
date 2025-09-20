package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.Locale;

@Service
public class TimeService {

    public String getCurrentTime() {
        LocalTime time = LocalTime.now();
        return time.toString();
    }

    public String getCurrentDate(){
        LocalDate date = LocalDate.now();
        return date.toString();
    }

    public String getCurrentDayOfWeek(){
        LocalDate today = LocalDate.now();
        return today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }
}
