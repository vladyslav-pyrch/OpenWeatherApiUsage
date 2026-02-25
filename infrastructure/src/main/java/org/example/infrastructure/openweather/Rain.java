package org.example.infrastructure.openweather;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Rain(
        @JsonProperty("1h") Double oneHour
) {}
