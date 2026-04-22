package lab_java_springboot_fundamentals_neww_04.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TimeService {

    public LocalTime getCurrentTime() {
        return LocalTime.now();
    }

    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    public String getCurrentDay() {
        return LocalDate.now().getDayOfWeek().toString();
    }
}