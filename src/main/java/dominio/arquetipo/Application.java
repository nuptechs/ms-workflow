package dominio.arquetipo;

import cloudsupport.configuration.defaults.EnableDefaultConfig;
import cloudsupport.configuration.EnableCloudsupport;
import cloudsupport.services.jobs.JobExecution;
import cloudsupport.services.jobs.JobManager;
import cloudsupport.spring.SpringContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaAuditing
@EnableCloudsupport
@EnableDefaultConfig
@EnableScheduling
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(Application.class, args);

//		// Como executar um Job
//		JobManager manager = SpringContext.get(JobManager.class);
//		JobExecution execution = manager.start("Exemplo6", "parametro1=valor1,parametro2=valor2", 3);
//
//		// Exemplo de como esperar um Job terminar
//		execution.awaitTermination();

	}
}
