package dominio.arquetipo.services.jobs.exemplo2;

import cloudsupport.services.jobs.BaseSchedule;
import cloudsupport.services.jobs.Schedule;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Executa o Job conforme expressão Cron.
 * O Spring por padrão não faz paralelismo de execução de um mesmo Scheduled.
 *
 * <p>No caso de Job produtor-consumidor, 1 (uma) thread é dedicada à produção,
 * demais aos consumos. Portanto, o parâmetro concurrency deve ser >= 2.</p>
 *
 * <p>Atenção: Cuidado com a primeira posição da Cron! Se for "*", significa que a Cron está
 * ativa durante todos os segundos do minuto, fazendo o Job ser executado repetidamente
 * até que a Cron se torne inativa (final do minuto). Sobre Cron no Spring:
 * https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/scheduling/support/CronExpression.html
 * </p>
 */
@Schedule
public class Exemplo2Schedule extends BaseSchedule {

    //@Scheduled(cron = "0 0/4 * * * *")
    public void schedule() {
        runJob(3);
    }

}
