package Service;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class WeatherService {

    private Random random = new Random();

    public double getTemperature() {
        return random.nextInt(51) - 10;
    }

    public String getCondition() {
        String[]conditions = {"Sunny", "Rainy", "Cloudy", "Windy"};
        int index = random.nextInt(conditions.length);
        return conditions[index];
    }

    public double getWindSpeed() {
        // Generates a number between 0 and 100
        return random.nextInt(101);
    }



}
