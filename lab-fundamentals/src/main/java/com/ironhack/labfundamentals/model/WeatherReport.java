package com.ironhack.labfundamentals.model;

public class WeatherReport {
    private  int temp;
    private String condition;
    private int windSpeed;

    public WeatherReport(int temp, String condition, int windSpeed) {
        setTemp(temp);
        setCondition(condition);
        setWindSpeed(windSpeed);
    }

    public double getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public int getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(int windSpeed) {
        this.windSpeed = windSpeed;
    }
}
