package org.example.api.contracts;

public record Weather (
        String condition,
        double temperature,
        double windSpeed
) { }
