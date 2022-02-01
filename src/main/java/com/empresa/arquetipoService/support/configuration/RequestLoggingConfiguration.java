package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.logging.RequestLoggingFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Enable Cloudsupport request logging filter
@Configuration
public class RequestLoggingConfiguration {

    @Bean
    public RequestLoggingFilter requestLoggingFilter() {
        return new RequestLoggingFilter();
    }
}
