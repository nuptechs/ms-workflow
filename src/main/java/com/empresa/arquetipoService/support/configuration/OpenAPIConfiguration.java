package com.empresa.arquetipoService.support.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Configure OpenAPI
@Configuration
public class OpenAPIConfiguration {

    @Value("${spring.application.name}")
    String serviceName;

    @Bean
    public OpenAPI publicApi() {
        return new OpenAPI()
                .info(new Info().title(serviceName + " API"));
    }
}
