package com.ironhack.labfundamentals.model;

public class TimeResponse {
    private String time;
    private String date;
    private String dayOfWeek;
    public TimeResponse(String time, String date, String dayOfWeek) {
        setTime(time);
        setDate(date);
        setDayOfWeek(dayOfWeek);

    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
}
