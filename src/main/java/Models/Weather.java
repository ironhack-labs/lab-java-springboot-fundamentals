package Models;

public class Weather {
    //public record WeatherReport(double temperature, String condition, double windSpeed) {}

    //Ein record ist eine spezielle Art von Klasse in Java (seit Version 14), die als reiner Datenträger dient. Wenn du ein record erstellst, schreibt Java automatisch im Hintergrund:
    //Ein Feld für jede Variable (z. B. temperature).
    //Einen Constructor, um die Daten zu setzen.
    //Getter-Methoden, um die Daten abzurufen (sie heißen hier einfach name(), statt getName()).
    //Hilfsmethoden wie toString() (damit du die Daten im Log lesen kannst).

    //Sichtbarkeit: Beim record generiert Java die Methoden automatisch. Bei der Klasse musst du sie explizit hinschreiben.
    //Getter-Namen:
    //Beim record heißt die Methode einfach time().
    //In einer klassischen Klasse nutzt man meist den Standard getTime().

    private double temperature;
    private String condition;
    private double windSpeed;

    public Weather(double temperature, String condition, double windSpeed) {
        this.temperature = temperature;
        this.condition = condition;
        this.windSpeed = windSpeed;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }


    @Override
    public String toString() {
        return "Weather" + temperature + " " +  condition + " " + windSpeed;
    }
}


//   Getter (Wichtig, damit Spring Boot die Daten in JSON umwandeln kann!)
//    public double getTemperature() { return temperature; }
//    public String getCondition() { return condition; }
//    public double getWindSpeed() { return windSpeed; }
//
//   Setter (Optional, falls du Daten später ändern willst)
//    public void setTemperature(double temperature) { this.temperature = temperature;


