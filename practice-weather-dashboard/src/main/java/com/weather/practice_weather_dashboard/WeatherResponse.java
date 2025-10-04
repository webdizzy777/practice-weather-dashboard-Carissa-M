package com.weather.practice_weather_dashboard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

// ignore unused JSON fields
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {

    // inner class for "main" part of the JSON response
    public static class Main {
        private double temp;
        private int humidity;

        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }

        public int getHumidity() { return humidity; }
        public void setHumidity(int humidity) { this.humidity = humidity; }
    }

    // inner class for "weather" part of the JSON response
    public static class Weather {
        private String description;

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    //store the "main" object for temp and humidity and then the "weather" in an array list of descriptions
    private Main main;
    private List<Weather> weather;


    public Main getMain() { return main; }
    public void setMain(Main main) { this.main = main; }

    public List<Weather> getWeather() { return weather; }
    public void setWeather(List<Weather> weather) { this.weather = weather; }
}
