package org.example.application.features.getweatherbycityname;

import org.example.application.dtos.WeatherDto;
import org.example.application.service.IWeatherService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetWeatherByCityNameHandler {
    private final IWeatherService weatherService;

    public GetWeatherByCityNameHandler(IWeatherService weatherService) {
        this.weatherService = weatherService;
    }

    public WeatherDto Handle(GetWeatherByCityNameQuery query) {
        // without any validation yet.
        return weatherService.getWeatherByCityName(query.cityName())
                .orElse(new WeatherDto("Unknown", 0.0, 0.0));
    }
}
