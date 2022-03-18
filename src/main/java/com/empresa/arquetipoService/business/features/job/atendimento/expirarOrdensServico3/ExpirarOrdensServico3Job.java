package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico3;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com implementação do evento
 * de mudança de estado, que contém totalizadores do andamento do processo.
 */
@Job
public class ExpirarOrdensServico3Job extends BaseBatchProducerConsumerJob<Long> {

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return LongStream.rangeClosed(1, 20).boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);
        sleep(1000);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-25s Andamento: %d / %d",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced()));
    }
}
