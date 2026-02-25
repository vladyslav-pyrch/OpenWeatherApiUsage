package org.example.infrastructure.openweather;

public record Weather(
        int id,
        String main,
        String description,
        String icon
) {}
