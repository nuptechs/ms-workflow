package dominio.arquetipo.services.jobs.exemplo3;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Executa o Job a uma taxa fixa.
 */
@Schedule
public class Exemplo3Schedule extends BaseSchedule {

    // Executa a cada 30s.
    // O Spring por padrão não faz paralelismo de execução de um mesmo Scheduled.
    //@Scheduled(fixedRate = 30000)
    public void schedule() {
		runJob(5);
    }
}
