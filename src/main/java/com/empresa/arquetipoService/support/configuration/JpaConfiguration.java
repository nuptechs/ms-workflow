package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.persistence.AuditorAwareImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;

// Enables Cloudsupport integration of Spring JPA Auditing with Spring Security
@Configuration
public class JpaConfiguration {

    @Bean
    public AuditorAware<String> auditorAware() { return new AuditorAwareImpl(); }
}
