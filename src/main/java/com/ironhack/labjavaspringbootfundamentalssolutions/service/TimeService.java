package com.ironhack.labjavaspringbootfundamentalssolutions.service;

import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
@Service
public class TimeService {

    public LocalTime getTime() {
        return LocalTime.now();
    }

    public DayOfWeek getDayOfTheWeek() {
        return LocalDate.now().getDayOfWeek();

    }

    public LocalDate getDate() {
        return LocalDate.now();
    }
}
