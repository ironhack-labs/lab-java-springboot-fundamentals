package lab_java_springboot_fundamentals_neww_04.dto;

public class WeatherResponse {

    private int temperature;
    private String condition;
    private int windSpeed;

    public WeatherResponse(int temperature, String condition, int windSpeed) {
        this.temperature = temperature;
        this.condition = condition;
        this.windSpeed = windSpeed;
    }

    public int getTemperature() {
        return temperature;
    }

    public String getCondition() {
        return condition;
    }

    public int getWindSpeed() {
        return windSpeed;
    }
}