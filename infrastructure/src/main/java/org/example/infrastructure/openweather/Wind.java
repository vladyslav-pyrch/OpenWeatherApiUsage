package org.example.infrastructure.openweather;

public record Wind(
        double speed,
        int deg,
        Double gust
) {}
