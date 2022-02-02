package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.business.ws.*;
import com.cloudsupport.components.WebClientComponent;
import com.cloudsupport.logging.RequestLoggingFilter;
import com.cloudsupport.persistence.AuditorAwareImpl;
import com.cloudsupport.persistence.PersistenceContext;
import com.cloudsupport.spring.AppLifecycle;
import com.cloudsupport.spring.SpringContext;
import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcRegistrations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.AuditorAware;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

// Enable Cloudsupport components
@Configuration
@Import({
        SpringContext.class,               // Required by Cloudsupport at all
        PersistenceContext.class,          // Required by ActiveRecord pattern and BaseEntity
        WebExceptionHandler.class,         // Error handler for REST
        WebErrorWhitelabel.class,          // Error Whitelabel enhancer for REST
        AppLifecycle.class,                // Banner and some stuff
        WebClientComponent.class,          // Component for remote webservices
        SwaggerTypeNameRegisterer.class    // Simpler scheme (model) names for Swagger/OpenApi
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

    // Cloudsupport API versioning
    @Bean
    public WebMvcRegistrations versionPrefixHandler() {
        return new WebMvcRegistrations() {
            @Override
            public RequestMappingHandlerMapping getRequestMappingHandlerMapping() {
                return new ApiVersionRequestMapping();
            }
        };
    }

    // Cloudsupport custom OpenApi auto tagging
    @Bean
    public OperationCustomizer tagCustomizer() {
        return new OperationTagsCustomizer();
    }
}
