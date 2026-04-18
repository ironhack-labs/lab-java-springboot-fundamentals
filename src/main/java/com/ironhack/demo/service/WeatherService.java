package com.ironhack.demo.service;

import org.springframework.stereotype.Service;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Servicio que simula datos meteorológicos usando números aleatorios.
 */
@Service
public class WeatherService {

    private static final String[] CONDITIONS = {"Sunny", "Rainy", "Cloudy", "Windy"};

    /**
     * Retorna temperatura aleatoria entre -10 y 40 grados.
     */
    public double getTemperature() {
        return ThreadLocalRandom.current().nextDouble(-10, 41);
    }

    /**
     * Retorna una condición climática aleatoria del array.
     */
    public String getCondition() {
        int index = ThreadLocalRandom.current().nextInt(CONDITIONS.length);
        return CONDITIONS[index];
    }

    /**
     * Retorna velocidad del viento aleatoria entre 0 y 100 km/h.
     */
    public double getWindSpeed() {
        return ThreadLocalRandom.current().nextDouble(0, 101);
    }
}
