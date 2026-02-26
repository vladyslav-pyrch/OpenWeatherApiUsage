package org.example.api.controllers;

import jakarta.validation.constraints.NotBlank;
import org.example.api.contracts.Weather;
import org.example.application.features.getweatherbycityname.GetWeatherByCityNameHandler;
import org.example.application.features.getweatherbycityname.GetWeatherByCityNameQuery;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {
    private final GetWeatherByCityNameHandler getWeatherByCityNameHandler;

    public WeatherController(GetWeatherByCityNameHandler getWeatherByCityNameHandler) {
        this.getWeatherByCityNameHandler = getWeatherByCityNameHandler;
    }

    @GetMapping("/weather")
    public Weather getWeather(@NotBlank @RequestParam String cityName) {
        var weather = getWeatherByCityNameHandler.Handle(
                new GetWeatherByCityNameQuery(cityName.trim())
        );

        return new Weather(
                weather.condition(),
                weather.temperature(),
                weather.windSpeed()
        );
    }
}
