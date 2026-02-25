package org.example.infrastructure.openweather;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Main(
        double temp,
        @JsonProperty("feels_like") double feelsLike,
        @JsonProperty("temp_min") double tempMin,
        @JsonProperty("temp_max") double tempMax,
        int pressure,
        int humidity,
        @JsonProperty("sea_level") Integer seaLevel,
        @JsonProperty("grnd_level") Integer groundLevel
) {}
