package dominio.arquetipo.services.jobs.exemplo3;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;

/**
 * Executa o Job a uma taxa fixa.
 * O Spring por padrão não faz paralelismo de execução de um mesmo Scheduled.
 */
@Schedule
public class Exemplo3Schedule extends BaseSchedule {

    //@Scheduled(fixedRate = 30000)
    public void schedule() {
		runJob(5);
    }
}
