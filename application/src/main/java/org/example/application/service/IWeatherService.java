package org.example.application.service;

import org.example.application.dtos.WeatherDto;

public interface IWeatherService {
    public WeatherDto getWeatherByCityName(String cityName);
}
