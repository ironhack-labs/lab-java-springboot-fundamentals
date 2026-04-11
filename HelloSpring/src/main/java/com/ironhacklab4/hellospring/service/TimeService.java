package com.ironhacklab4.hellospring.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DayOfWeek;

@Service
public class TimeService {

    public LocalTime getCurrentTime() {
        return LocalTime.now();
    }

    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    public DayOfWeek getCurrentDay() {
        return LocalDate.now().getDayOfWeek();
    }
}