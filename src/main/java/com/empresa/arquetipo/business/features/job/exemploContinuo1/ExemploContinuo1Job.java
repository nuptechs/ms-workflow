package com.empresa.arquetipo.business.features.job.exemploContinuo1;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo contínuo:
 * <ul>
 *     <li>Uma quantidade de itens é produzida sempre que o tamanho da fila de processamento
 *         ficar abaixo de um "threshold".</li>
 *     <li>Os itens produzidos são adicionados na fila de processamento, que é do tipo FIFO.</li>
 *     <li>Os itens da fila são consumidos de maneira multithread.</li>
 *     <li>Esse processo numa termina por si só.</li>
 * </ul>
 */
@Job
public class ExemploContinuo1Job extends BaseContinuousProducerConsumerJob<Long> {

    @Inject
    private ExemploContinuo1Service service;

    public ExemploContinuo1Job() {
        super(3); // threshold: O produceChunk() será chamado se o buffer atingir esse mínimo
    }

    @Override
    protected Collection<Long> produceChunk(JobParams jobParams) {
        return service.produzirMais();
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
