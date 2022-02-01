package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.spring.AppLifecycle;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Enable Cloudsupport AppLifecycle component (banner and some stuff)
@Configuration
@Import(AppLifecycle.class)
public class AppLifecycleConfiguration {

}
