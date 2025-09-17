package com.example.WeatherClock;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;


public class TimeService {
    public static String getCurrentTime() {
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return currentTime.format(formatter);
    }

    public static String getCurrentDate() {
        LocalDate currentDate = LocalDate.now();
        return currentDate.toString();
    }

    public static String getCurrentDayOfTheWeek() {
        LocalDate currentDate = LocalDate.now();
        return currentDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }
}
