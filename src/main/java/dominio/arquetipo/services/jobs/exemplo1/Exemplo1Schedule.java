package dominio.arquetipo.services.jobs.exemplo1;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.JobManager;
import cloudsupport.services.jobs.Schedule;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.inject.Inject;

/**
 * Executa o Job a uma taxa fixa.
 *
 * Por padrão não ocorre paralelismo deste agendamento, mesmo que o Job demore mais que o intervalo da taxa.
 * Obs: A quantidade total de Jobs em paralelo é definida por 'spring.task.scheduling.pool.size'.
 */
@Schedule
public class Exemplo1Schedule extends BaseSchedule {

    // A cada 30s
    @Scheduled(fixedRate = 30000)
    public void schedule() {
		runJob("parametro1=valor1,parametro2=valor2",3);
    }
}
