package com.greeting.greeting.Services;

//Create a TimeService class that has methods to:
//
//Get current time
//Get current date
//Get current day of the week

import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;

@Service
public class TimeService {

    public String getCurrentTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }

    public String getCurrentDate() {
        return LocalDate.now().toString();
    }


    public String getCurrentDay() {
        return LocalDateTime.now().getDayOfWeek().toString();
    }

    public String getCurrentAll() {
        return "Currently, it is " + getCurrentDay() + " " + getCurrentDate() + ". and the time is " + getCurrentTime();
    }


}
