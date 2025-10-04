package com.weather.practice_weather_dashboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class WeatherController{

    private final String apiKey = "YOUR_API_KEY_HERE";

    @GetMapping("/weather") 
    public WeatherResponse getWeather(@RequestParam String city) {
        RestTemplate restTemplate = new RestTemplate();

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        return restTemplate.getForObject(url, WeatherResponse.class);
    }
}
