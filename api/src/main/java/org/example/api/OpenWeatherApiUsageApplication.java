package org.example.api;

import org.example.infrastructure.openweather.OpenWeatherProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication(scanBasePackages = "org.example")
@EnableConfigurationProperties({OpenWeatherProperties.class})
public class OpenWeatherApiUsageApplication {
    public static void main(String[] args) {
        SpringApplication.run(OpenWeatherApiUsageApplication.class, args);
    }
}
