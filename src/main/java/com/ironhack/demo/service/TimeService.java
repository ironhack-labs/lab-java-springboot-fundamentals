package com.ironhack.demo.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Servicio que obtiene información de fecha y hora actual del sistema.
 */
@Service
public class TimeService {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Retorna la hora actual formateada.
     */
    public String getCurrentTime() {
        return LocalTime.now().format(TIME_FORMAT);
    }

    /**
     * Retorna la fecha actual formateada.
     */
    public String getCurrentDate() {
        return LocalDate.now().format(DATE_FORMAT);
    }

    /**
     * Retorna el día de la semana actual.
     */
    public String getCurrentDayOfWeek() {
        return LocalDate.now().getDayOfWeek().toString();
    }
}
