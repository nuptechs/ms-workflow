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

    // Minuto 0 de cada hora e repete a cada 4min.
    //
    // Atenção: Cuidado com a primeira posição da Cron! Se for "*", significa que a Cron está
    // ativa durante todos os segundos do minuto, fazendo o Job ser executado repetidamente
    // até que a Cron se torne inativa (final do minuto).
    //
    // Sobre Cron no Spring:
    // https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/scheduling/support/CronExpression.html
    @Scheduled(cron = "0 0/4 * * * *")
    public void schedule() {
        runJob(3);
    }

}
