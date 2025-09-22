package com.ironhack.labjavaspringbootfundamentalssolutions.model;

public class WeatherAll {
    private int temp;
    private String con;
    private int wind;

    public WeatherAll(int temp, String con, int wind) {
        this.con = con;
        this.temp = temp;
        this.wind = wind;
    }

    public int getWind() {
        return wind;
    }

    public String getCon() {
        return con;
    }

    public int getTemp() {
        return temp;
    }
}
