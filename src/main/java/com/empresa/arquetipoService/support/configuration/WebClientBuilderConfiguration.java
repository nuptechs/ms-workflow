package com.empresa.arquetipoService.support.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

// Spring WebClient.Builder, required by Cloudsupport WebClientComponent
@Configuration
public class WebClientBuilderConfiguration {

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
