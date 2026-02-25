package org.example.api;

import org.example.infrastructure.openweather.OpenWeatherClient;
import org.example.infrastructure.openweather.OpenWeatherProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientConfig {
    @Bean
    public OpenWeatherClient openWeatherApi(
            RestClient.Builder builder,
            OpenWeatherProperties properties) {
        RestClient client = builder
                .baseUrl(properties.getBaseUrl())
                .build();

        return HttpServiceProxyFactory
                .builderFor(RestClientAdapter.create(client))
                .build()
                .createClient(OpenWeatherClient.class);
    }
}
