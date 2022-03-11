package com.empresa.arquetipoService;

import com.cloudsupport.business.job.JobRunner;
import com.cloudsupport.spring.SpringContext;
import com.cloudsupport.support.configuration.EnableDefaultConfig;
import com.cloudsupport.suppport.configuration.EnableCloudsupport;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableCloudsupport
@EnableDefaultConfig
public class Application {

	public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(Application.class, args);

		JobRunner runner = SpringContext.get(JobRunner.class);
		runner.run("cancelarOsAntiga3", null, 5);

	}
}
