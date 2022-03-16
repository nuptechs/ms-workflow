package com.empresa.arquetipoService;

import com.cloudsupport.business.batch.BatchExecution;
import com.cloudsupport.business.batch.BatchManager;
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

		BatchManager batchManager = SpringContext.get(BatchManager.class);
		BatchExecution execution = batchManager.start("ExpirarOrdensServico4", null, 5);

//		execution.awaitTermination();
//		ctx.close();
//		System.exit(0);
	}
}
