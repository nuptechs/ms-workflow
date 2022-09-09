package com.empresa.arquetipo.business.features.job.exemploContinuo2;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo contínuo onde a produção pode
 * eventualmente retornar vazio. Nesse caso o evento 'onEmptyProduction' é chamado,
 * cuja implementação padrão na classe mãe é dormir (sleep) por 5 segundos.
 */
@Job
public class ExemploContinuo2Job extends BaseContinuousProducerConsumerJob<Long> {

    @Inject
    private ExemploContinuo2Service service;

    public ExemploContinuo2Job() {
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
        logger.info(String.format("Evento %-25s Produzido: %d \tConsumido: %d\tFila: %d\tProcessando: %d",
                state.getEvent().toString(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()
        ));
    }
}
