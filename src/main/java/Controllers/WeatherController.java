package Controllers;

import Models.Weather;
import Service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
@RequestMapping("/weather")

public class WeatherController {

    Logger myLogger = Logger.getLogger("WeatherController");

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/temperature")
    public double getTemp() {
        myLogger.info("Fetching temperature... :D");
        return weatherService.getTemperature();
    }

    @GetMapping("/condition")
    public String getCondition() {
        myLogger.info("Fetching weather condition... :D");
        return weatherService.getCondition();
    }

    @GetMapping("/wind")
    public double getWind() {
        myLogger.info("Fetching wind speed... :D");
        return weatherService.getWindSpeed();
    }

    @GetMapping("/all")
    public Weather getAll() {
        myLogger.info("Generating full weather report model! :D");
        return new Weather(
                weatherService.getTemperature(),
                weatherService.getCondition(),
                weatherService.getWindSpeed()
        );
    }
}
