package org.example.infrastructure.openweather;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record CurrentWeatherResponse(
        Coord coord,
        List<Weather> weather,
        String base,
        Main main,
        Integer visibility,
        Wind wind,
        Clouds clouds,
        Rain rain,
        Snow snow,
        Long dt,
        Sys sys,
        Integer timezone,
        Long id,
        String name,
        Integer cod
) {}

