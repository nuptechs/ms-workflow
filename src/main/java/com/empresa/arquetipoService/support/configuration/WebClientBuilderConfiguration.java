package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.components.WebClientComponent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.web.reactive.function.client.WebClient;

// Configure WebClient.Builder, required by Cloudsupport WebClientComponent
@Configuration
@Import(WebClientComponent.class)
public class WebClientBuilderConfiguration {

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
