package com.workshop.labspringbootfundamentals.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TimeService {

    public String getTime() {
        return LocalTime.now().toString();
    }

    public String getDate() {
        return LocalDate.now().toString();
    }

    public String getCurrentDayOfWeek() {
        return LocalDate.now().getDayOfWeek().toString();
    }
}