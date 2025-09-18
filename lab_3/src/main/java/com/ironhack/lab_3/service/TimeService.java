package com.ironhack.lab_3.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class TimeService {
    public String getCurrentTime() {
        return LocalDateTime.now().toString();
    }

    public String getCurrentDate() {
        return LocalDate.now().toString();
    }

    public String getCurrentDay() {
        return LocalDate.now().getDayOfWeek().toString();
    }
}
