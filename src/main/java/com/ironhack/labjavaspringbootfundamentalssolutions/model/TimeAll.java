package com.ironhack.labjavaspringbootfundamentalssolutions.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;

public class TimeAll {
    LocalTime time;
    LocalDate date;
    DayOfWeek day;

    public TimeAll(LocalTime time, LocalDate date, DayOfWeek day) {
        this.time = time;
        this.date = date;
        this.day = day;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public DayOfWeek getDay() {
        return day;
    }

    public void setDay(DayOfWeek day) {
        this.day = day;
    }
}
