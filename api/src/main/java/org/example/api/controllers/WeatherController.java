package org.example.api.controllers;

import org.example.api.contracts.Weather;
import org.example.application.features.getweatherbycityname.GetWeatherByCityNameHandler;
import org.example.application.features.getweatherbycityname.GetWeatherByCityNameQuery;
import org.example.infrastructure.openweather.OpenWeatherProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {
    private final GetWeatherByCityNameHandler getWeatherByCityNameHandler;

    public WeatherController(GetWeatherByCityNameHandler getWeatherByCityNameHandler) {
        this.getWeatherByCityNameHandler = getWeatherByCityNameHandler;
    }

    @GetMapping("/weather")
    public Weather getWeather(String cityName) {
        var weather = getWeatherByCityNameHandler.Handle(new GetWeatherByCityNameQuery(cityName));

        return new Weather(
                weather.condition(),
                weather.temperature(),
                weather.windSpeed()
        );
    }
}
