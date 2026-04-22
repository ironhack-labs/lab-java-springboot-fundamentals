package Service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class TimeService {

    public String getCurrentTime() {
        return LocalTime.now().toString(); }

    public String getCurrentDate() {
        return LocalDate.now().toString(); }

    public String getDayOfWeek() {
        return LocalDate.now().getDayOfWeek().name(); }

}
