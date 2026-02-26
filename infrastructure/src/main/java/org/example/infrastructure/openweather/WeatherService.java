package org.example.infrastructure.openweather;

import org.example.application.dtos.WeatherDto;
import org.example.application.service.IWeatherService;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Optional;

@Service
public class WeatherService implements IWeatherService {
    private final OpenWeatherClient openWeatherClient;

    private final OpenWeatherProperties openWeatherProperties;

    public WeatherService(OpenWeatherClient openWeatherClient, OpenWeatherProperties openWeatherProperties) {
        this.openWeatherClient = openWeatherClient;
        this.openWeatherProperties = openWeatherProperties;
    }

    @Override
    public Optional<WeatherDto> getWeatherByCityName(String cityName) {
        try {
            var response = openWeatherClient.getByCityName(cityName, openWeatherProperties.getApiKey());
            return Optional.of(new WeatherDto(
                    response.weather().getFirst().main(),
                    response.main().temp(),
                    response.wind().speed()
            ));
        }
        catch (HttpClientErrorException exception) {
            return Optional.empty();
        }
    }
}
