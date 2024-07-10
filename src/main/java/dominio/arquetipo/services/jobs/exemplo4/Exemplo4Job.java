package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.jobs.BaseProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobManager;
import cloudsupport.services.jobs.JobParams;
import jakarta.inject.Inject;

import java.util.Collection;

/**
 * <p>Exemplo de processo produtor-consumidor no modo "infinito" (nunca termina).
 * Neste exemplo, ocorrerá a produção de mais itens sempre que a fila de processamento
 * ficar abaixo de um "threshold". Foi implementado o evento onStateChange para fazer log
 * do andamento da fila (buffer). Também foi implementado o método start, executado uma vez
 * antes da primeira produção.</p>
 *
 * <p>Para gerenciar os processos via API Java:</p>
 * <ul>
 *     <li>{@link JobManager#start(String, String, Integer)}</li>
 *     <li>{@link JobManager#requestStop(long)}</li>
 *     <li>{@link JobManager#listRunningJobs()}</li>
 *     <li>{@link JobManager#wakeUp(long)}</li>
 *     <li>{@link JobManager#awaitTermination(long)}</li>
 *     <li>Consulte o manual do Cloudsupport ou JavaDoc para mais opções</li>
 * </ul>
 *
 * <p>Para gerenciar os processos via Actuator:</p>
 * <ul>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/start?jobName=Xxxx&jobParams=Yyyy&concurrency=K</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/stop?instanceUid=Xxxx</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/running</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/wakeup?jobName=Xxxx</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/schedules</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/configurations</a></li>
 *     <li><a href="#">http://localhost:8282/actuator/cloudsupportjobs/configuration?jobName=Xxxx&key=scheduling&value=false</a></li>
 *     <li>Consulte o manual do Cloudsupport para mais opções</li>
 * </ul>
 */
@Job
public class Exemplo4Job extends BaseProducerConsumerJob<Long> {

    @Inject
    private Exemplo4Service service;

    // Fixa a quantidade de threads
    @Override
    protected Integer concurrency() {
        return 5;
    }

    // Habilita o modo "infinito"
    @Override
    protected boolean shouldProduceMore() {
        return true;
    }

    // Se eventualmente o método produzir retornar nulo ou lista vazia, o motor de jobs
    // tentará produzir novamente após este delay (20 segundos). A implementação deste método
    // é opcional. Por padrão são 5 segundos.
    @Override
    protected int productionRetryDelay() {
        return 20;
    }

    // Nova produção ocorrerá se a fila estiver igual ou abaixo deste threshold. A implementação
    // deste método é opcional. O valor padrão é -1, que significa que o motor de rotinas irá
    // aguardar o esvaziamento da fila bem como a conclusão de todos os consumos antes de realizar
    // nova produção. Neste caso não há paralelismo entre produtor e consumidor.
    @Override
    protected int queueThreshold() {
        return 3;
    }

    @Override
    protected void start(JobParams jobParams) {
        service.preparar();
    }

    @Override
    protected Collection<Long> produce(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    @Override
    protected void onStateChange(State state) {
        if (state.getEvent() == Event.ITEM_DISPATCHED || state.getEvent() == Event.ITEM_CONSUMED) {
            logger.info(String.format("Job Exemplo4 evento %-25s produzido: %d \tconsumido: %d\tfila: %d\tprocessando: %d",
                    state.getEvent().toString(),
                    state.getCountItemsProduced(),
                    state.getCountItemsConsumed(),
                    state.getCurrentQueueSize(),
                    state.getCurrentProcessingCount()
            ));
        }
    }
}
