package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Executa o Job com um delay fixo.
 */
@Schedule
public class Exemplo4Schedule extends BaseSchedule {

    // Executa a cada 30s.
    // O Spring por padrão não faz paralelismo de execução de um mesmo Scheduled.
    // No presente caso, o processo é infinito. O efeito do fixedDelay é
    // recomeçar o job em caso de falha.
    //@Scheduled(fixedDelay = 30000)
    public void schedule() {
		runJob(4);
    }
}
