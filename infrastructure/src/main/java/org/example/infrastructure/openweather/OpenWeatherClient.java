package org.example.infrastructure.openweather;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface OpenWeatherClient {
    @GetExchange
    public CurrentWeatherResponse getByCoordinates(
            @RequestParam("lat") double lat,
            @RequestParam("lon") double lon,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    @GetExchange
    public CurrentWeatherResponse getByCityName(
            @RequestParam("q") String city,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    @GetExchange
    public CurrentWeatherResponse getByCityId(
            @RequestParam("id") long cityId,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    @GetExchange
    public CurrentWeatherResponse getByZip(
            @RequestParam("zip") String zip,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );
}
