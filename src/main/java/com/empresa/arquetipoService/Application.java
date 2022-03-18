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
		final JobExecution execution = manager.start("ExpirarOrdensServico5", null, 3);
		Thread t = new Thread(() -> {
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {}
			execution.requestStop();
		});
		t.run();
//		execution.awaitTermination();
//		ctx.close();
//		System.exit(0);
	}
}
