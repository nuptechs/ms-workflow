package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.jobs.BaseProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;
import cloudsupport.services.jobs.JobManager;

import javax.inject.Inject;
import java.util.Collection;

/**
 * <p>Exemplo de processo produtor-consumidor no modo "infinito" (nunca termina).
 * Neste exemplo, ocorrerá a produção mais itens sempre que a fila de processamento
 * ficar abaixo de um "threshold". Foi implementado o evento onStateChange para fazer log
 * do andamento da fila (buffer).</p>
 *
 * <p>É possível parar o processo via API Java {@link JobManager#requestStop(long)} ou
 * via endpoint do Actuator, ex:
 * <pre>http://localhost:8282/actuator/cloudsupportjobs/stop?instanceUid=Xxxx</pre></p>
 *
 * <p>O instanceUid pode ser obtido a partir do log no console, via API Java
 * {@link JobManager#listRunningJobs()} ou via endpoint do Actuator:
 * <pre>http://localhost:8282/actuator/cloudsupportjobs/registry</pre></p>
 */
@Job
public class Exemplo4Job extends BaseProducerConsumerJob<Long> {

    @Inject
    private Exemplo4Service service;

    // Habilita o modo "infinito"
    @Override
    protected boolean shouldProduceMore() {
        return true;
    }

    // Se eventualmente o método produzir retornar nulo ou lista vazia, o motor de jobs
    // tentará produzir novamente após este delay (10 segundos). A implementação deste método
    // é opcional. Por padrão são 5 segundos.
    @Override
    protected int productionRetryDelay() {
        return 10;
    }

    // Nova produção ocorrerá se a fila estiver igual ou abaixo deste threshold. A implementação
    // deste método é opcional. O valor padrão é 1.
    @Override
    protected int queueThreshold() {
        return 3;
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
        logger.info(String.format("Job Exemplo4 evento %-25s produzido: %d \tconsumido: %d\tfila: %d\tprocessando: %d",
                state.getEvent().toString(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()
        ));
    }
}
