package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.suppport.configuration.AllinoneConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Enable Cloudsupport components and configurations
@Configuration
@Import({
        AllinoneConfiguration.class,
})
public class CloudsupportConfiguration {
}
