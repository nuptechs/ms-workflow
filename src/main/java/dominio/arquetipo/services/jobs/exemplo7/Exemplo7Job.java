package dominio.arquetipo.services.jobs.exemplo7;

import cloudsupport.services.jobs.BaseContinuousProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo contínuo onde a produção pode
 * eventualmente retornar vazio. Nesse caso o evento 'onEmptyProduction' é chamado,
 * cuja implementação padrão na classe mãe é dormir (sleep) por 5 segundos.
 */
@Job
public class Exemplo7Job extends BaseContinuousProducerConsumerJob<Long> {

    @Inject
    private Exemplo7Service service;

    public Exemplo7Job() {
        super(2); // threshold: O produceChunk() será chamado se o buffer atingir esse mínimo
    }

    @Override
    protected Collection<Long> produceChunk(JobParams jobParams) {
        return service.produzirMais();
    }

    @Override
    protected void onEmptyProduction(JobParams jobParams) {
        sleep(10000L);
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Job 7 evento %-25s produzido: %d \tconsumido: %d\tfila: %d\tprocessando: %d",
                state.getEvent().toString(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()
        ));
    }
}
