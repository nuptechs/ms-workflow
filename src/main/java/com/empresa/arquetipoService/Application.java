package com.empresa.arquetipoService;

import com.cloudsupport.business.job.JobExecution;
import com.cloudsupport.business.job.JobManager;
import com.cloudsupport.spring.SpringContext;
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

		JobManager manager = SpringContext.get(JobManager.class);
		JobExecution execution = manager.start("ExpirarOrdensServico5", "parametro1=valor1,parametro2=valor2", 3); sleep();
		JobExecution execution2 = manager.start("ExpirarOrdensServico3", null, 3); sleep();
		JobExecution execution3 = manager.start("ExpirarOrdensServico1", null, 3); sleep();
		JobExecution execution4 = manager.start("ExpirarOrdensServico4", null, 3); sleep();
		JobExecution execution5 = manager.start("ExpirarOrdensServico4", null, 3);

//		execution.awaitTermination();
//		ctx.close();
//		System.exit(0);
	}

	private static void sleep() {
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {}
	}
}
