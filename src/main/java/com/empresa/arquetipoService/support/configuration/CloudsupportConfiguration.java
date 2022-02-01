package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.business.ws.ControllerExceptionHandler;
import com.cloudsupport.business.ws.RequestErrorAttributes;
import com.cloudsupport.persistence.PersistenceContext;
import com.cloudsupport.spring.SpringContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Enable Cloudsupport components
@Configuration
@Import({
        SpringContext.class,      // Required by Cloudsupport at all
        PersistenceContext.class, // Required by ActiveRecord pattern and BaseEntity
        ControllerExceptionHandler.class,  // Error handler for REST
        RequestErrorAttributes.class       // Error enhancer for REST
})
public class CloudsupportConfiguration {
}
