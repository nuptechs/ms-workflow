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

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication
@EnableJpaAuditing
@EnableCloudsupport
@EnableDefaultConfig
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(Application.class, args);

//		for (int i = 1; i<=30; i++) {
//			try { // Simula um tempo de processamento
//				Thread.sleep(1000);
//			} catch (InterruptedException e) { }
//			System.out.println(""+i);
//		}
//
//		ExecutorService executorService = Executors.newFixedThreadPool(1);


		BatchManager batchManager = SpringContext.get(BatchManager.class);
		BatchExecution execution = batchManager.start("expirarOrdensServico1", null, 1);
		execution.awaitTermination();
		ctx.close();
		System.exit(0);
	}

	protected static long sleep(long millis) {
		long start = System.currentTimeMillis();
		try {
			Thread.sleep(millis);
		} catch (InterruptedException ignored) { }
		return System.currentTimeMillis() - start;
	}
}
