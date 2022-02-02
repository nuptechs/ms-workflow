package com.empresa.arquetipoService;

import com.cloudsupport.support.configuration.EnableDefaultConfig;
import com.cloudsupport.suppport.configuration.EnableCloudsupport;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableCloudsupport
@EnableDefaultConfig
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
