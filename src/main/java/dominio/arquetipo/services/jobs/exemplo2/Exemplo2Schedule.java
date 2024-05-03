package dominio.arquetipo.services.jobs.exemplo2;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Executa o Job conforme expressão Cron.
 *
 * Por padrão não ocorre paralelismo deste agendamento, mesmo que o Job demore mais que o intervalo da Cron.
 * Obs: A quantidade total de Jobs em paralelo é definida por 'spring.task.scheduling.pool.size'.
 */
@Schedule
public class Exemplo2Schedule extends BaseSchedule {

    @Scheduled(cron = "* 0/4 * * * ?") // Minuto 0 de cada hora e repete a cada 4min.
    public void schedule() {
        runJob("Exemplo2",
                null,
                3);
    }
}
