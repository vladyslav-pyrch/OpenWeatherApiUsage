package org.example.application.features.getweatherbycityname;

import org.example.application.dtos.WeatherDto;
import org.example.application.service.IWeatherService;
import org.springframework.stereotype.Service;

@Service
public class GetWeatherByCityNameHandler {
    private final IWeatherService weatherService;

    public GetWeatherByCityNameHandler(IWeatherService weatherService) {
        this.weatherService = weatherService;
    }

    public WeatherDto Handle(GetWeatherByCityNameQuery query) {
        // without any validation yet.
        return weatherService.getWeatherByCityName(query.cityName());
    }
}
