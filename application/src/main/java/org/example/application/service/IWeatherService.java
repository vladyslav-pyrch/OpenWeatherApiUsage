package org.example.application.service;

import org.example.application.dtos.WeatherDto;

import java.util.Optional;

public interface IWeatherService {
    public Optional<WeatherDto>  getWeatherByCityName(String cityName);
}
