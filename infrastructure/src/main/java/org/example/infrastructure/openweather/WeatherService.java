package org.example.infrastructure.openweather;

import org.example.application.dtos.WeatherDto;
import org.example.application.service.IWeatherService;
import org.springframework.stereotype.Service;

@Service
public class WeatherService implements IWeatherService {
    private final OpenWeatherClient openWeatherClient;

    private final OpenWeatherProperties openWeatherProperties;

    public WeatherService(OpenWeatherClient openWeatherClient, OpenWeatherProperties openWeatherProperties) {
        this.openWeatherClient = openWeatherClient;
        this.openWeatherProperties = openWeatherProperties;
    }

    @Override
    public WeatherDto getWeatherByCityName(String cityName) {
        var response = openWeatherClient.getByCityName(cityName, openWeatherProperties.getApiKey());
        return new WeatherDto(
                response.weather().getFirst().main(),
                response.main().temp(),
                response.wind().speed()
        );
    }
}
