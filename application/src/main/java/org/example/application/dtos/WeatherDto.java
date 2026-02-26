package org.example.application.dtos;

public record WeatherDto(
        String condition,
        double temperature,
        double windSpeed
) { }
