package com.empresa.arquetipo.business.features.job.exemploBatch3;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com implementação do evento
 * de mudança de estado, que contém totalizadores do andamento do processo.
 */
@Job
public class ExemploBatch3Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private ExemploBatch3Service service;

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-25s Andamento: %d / %d",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced()
        ));
    }
}
