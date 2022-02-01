package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.business.ws.ControllerExceptionHandler;
import com.cloudsupport.business.ws.ErrorWebWhitelabel;
import com.cloudsupport.components.WebClientComponent;
import com.cloudsupport.logging.RequestLoggingFilter;
import com.cloudsupport.persistence.AuditorAwareImpl;
import com.cloudsupport.persistence.PersistenceContext;
import com.cloudsupport.spring.AppLifecycle;
import com.cloudsupport.spring.SpringContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.AuditorAware;

// Enable Cloudsupport components
@Configuration
@Import({
        SpringContext.class,               // Required by Cloudsupport at all
        PersistenceContext.class,          // Required by ActiveRecord pattern and BaseEntity
        ControllerExceptionHandler.class,  // Error handler for REST
        ErrorWebWhitelabel.class,          // Error Whitelabel enhancer for REST
        AppLifecycle.class,                // Banner and some stuff
        WebClientComponent.class           // Component for remote webservices
})
public class CloudsupportConfiguration {

    // Cloudsupport integration of Spring JPA Auditing with Spring Security
    @Bean
    public AuditorAware<String> auditorAware() { return new AuditorAwareImpl(); }

    // Cloudsupport request logging filter
    @Bean
    public RequestLoggingFilter requestLoggingFilter() {
        return new RequestLoggingFilter();
    }
}
