package dominio.arquetipo.services.jobs.exemplo1;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Executa o Job a uma taxa fixa.
 */
@Schedule
public class Exemplo1Schedule extends BaseSchedule {

    // Executa a cada 30s.
    // O Spring por padrão não faz paralelismo de execução de um mesmo Scheduled.
    //@Scheduled(fixedRate = 10000)
    public void schedule() {
		runJob("parametro1=valor1, parametro2=valor2",3);
    }
}
