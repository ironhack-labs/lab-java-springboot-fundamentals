package com.ironhack.lab.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * TimeService — Provides current time, date and day of the week.
 * Task 5 of the lab.
 */
@Service
public class TimeService {

    /**
     * Returns the current time in HH:mm:ss format.
     */
    public String getCurrentTime() {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
    }

    /**
     * Returns the current date in yyyy-MM-dd format.
     */
    public String getCurrentDate() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    /**
     * Returns the current day of the week (e.g. MONDAY).
     */
    public String getCurrentDayOfWeek() {
        return LocalDate.now().getDayOfWeek().toString();
    }
}
