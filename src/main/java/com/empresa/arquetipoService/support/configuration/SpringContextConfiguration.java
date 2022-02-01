package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.spring.SpringContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Configure Cloudsupport SpringContext, required by Cloudsupport at all
@Configuration
@Import(SpringContext.class)
public class SpringContextConfiguration {
}
