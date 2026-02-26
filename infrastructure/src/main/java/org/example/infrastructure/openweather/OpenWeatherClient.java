package org.example.infrastructure.openweather;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;

public interface OpenWeatherClient {
    default public CurrentWeatherResponse getByCoordinates(
            double lat,
            double lon,
            String apiKey
    ) {
        return getByCoordinates(lat, lon, apiKey, "metric", "en");
    }

    @GetExchange
    public CurrentWeatherResponse getByCoordinates(
            @RequestParam("lat") double lat,
            @RequestParam("lon") double lon,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    default public CurrentWeatherResponse getByCityName(
            String city,
            String apiKey
    ) {
        return getByCityName(city, apiKey, "metric", "en");
    }

    @GetExchange
    public CurrentWeatherResponse getByCityName(
            @RequestParam("q") String city,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    default CurrentWeatherResponse getByCityId(long cityId, String apiKey) {
        return getByCityId(cityId, apiKey, "metric", "en");
    }

    @GetExchange
    public CurrentWeatherResponse getByCityId(
            @RequestParam("id") long cityId,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );

    default CurrentWeatherResponse getByZip(String zip, String apiKey) {
        return getByZip(zip, apiKey, "metric", "en");
    }

    @GetExchange
    public CurrentWeatherResponse getByZip(
            @RequestParam("zip") String zip,
            @RequestParam("appid") String apiKey,
            @RequestParam(value = "units", required = false) String units,
            @RequestParam(value = "lang", required = false) String lang
    );
}
