package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.persistence.PersistenceContext;
import com.cloudsupport.spring.AppLifecycle;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

// Enable Cloudsupport PersistenceContext, required by Active Record and BaseEntity
@Configuration
@Import(PersistenceContext.class)
public class PersistenceContextConfiguration {
}
