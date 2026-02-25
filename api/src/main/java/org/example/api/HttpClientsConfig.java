package org.example.api;

import org.example.infrastructure.openweather.OpenWeatherApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientsConfig {
    @Bean
    public OpenWeatherApi openWeatherApi(RestClient.Builder builder) {
        RestClient client = builder
                .baseUrl("https://service-a.com")
                .build();

        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(client))
                .build()
                .createClient(OpenWeatherApi.class);
    }
}