package lab_java_springboot_fundamentals_neww_04.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class TimeResponse {

    private LocalTime time;
    private LocalDate date;
    private String day;

    public TimeResponse(LocalTime time, LocalDate date, String day) {
        this.time = time;
        this.date = date;
        this.day = day;
    }

    public LocalTime getTime() {
        return time;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDay() {
        return day;
    }
}