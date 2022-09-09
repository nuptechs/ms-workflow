package com.empresa.arquetipo;

import com.cloudsupport.support.configuration.EnableDefaultConfig;
import com.cloudsupport.suppport.configuration.EnableCloudsupport;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableCloudsupport
@EnableDefaultConfig
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(Application.class, args);

//		JobManager manager = SpringContext.get(JobManager.class);
//		JobExecution execution = manager.start("ExemploBatch1", "parametro1=valor1,parametro2=valor2", 3);
//		execution.awaitTermination();
//		ctx.close();
//		System.exit(0);
	}
}
