package org.example.infrastructure.openweather;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Snow(
        @JsonProperty("1h") Double oneHour
) {}
