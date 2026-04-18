package com.ironhack.labfundamentals.service;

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

    public String getCurrentDayOfWeek() {
        return LocalDate.now().getDayOfWeek().toString();
    }

}
