package org.example.infrastructure.openweather;

public record Sys(
        Integer type,
        Integer id,
        String country,
        Long sunrise,
        Long sunset
) {}
