package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.business.ws.ControllerExceptionHandler;
import com.cloudsupport.business.ws.RequestErrorAttributes;
import com.cloudsupport.persistence.PersistenceContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Enable Cloudsupport components for REST
@Configuration
@Import({ControllerExceptionHandler.class,RequestErrorAttributes.class})
public class WebservicesConfiguration {
}
