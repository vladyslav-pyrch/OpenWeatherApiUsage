package org.example.application.features.getweatherbycityname;

import org.example.application.service.IWeatherService;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("request")
@Component
public class GetWeatherByCityNameHandler {
    private final IWeatherService weatherService;

    public GetWeatherByCityNameHandler(IWeatherService weatherService) {
        this.weatherService = weatherService;
    }

    public void Handle(GetWeatherByCityNameQuery query) {
    }
}
