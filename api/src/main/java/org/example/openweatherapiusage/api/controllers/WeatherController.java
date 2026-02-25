package org.example.openweatherapiusage.api.controllers;

import org.example.openweatherapiusage.api.contracts.Weather;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    @GetMapping("/weather")
    public Weather getWeather() {
        var weather = new Weather();
        weather.condition = "Sunny";
        weather.temperature = 25.0f;
        weather.windSpeed = 5.0f;

        return weather;
    }
}
