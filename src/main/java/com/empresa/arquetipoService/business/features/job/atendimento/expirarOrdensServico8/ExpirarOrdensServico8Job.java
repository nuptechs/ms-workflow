package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico8;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;
import org.apache.commons.lang3.RandomUtils;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de teste de alta concorrência de um processo produtor-consumidor do tipo
 * contínuo. O objetivo é verificar se haverá algum travamento, dead lock, erro nas
 * tolizações, memory leak ou outro bug.
 */
@Job
public class ExpirarOrdensServico8Job extends BaseContinuousProducerConsumerJob<Long> {

    private int offset = 0;

    protected ExpirarOrdensServico8Job() {
        super(2);
    }

    @Override
    protected Collection<Long> produceChunk(JobParams jobParams) {
        Collection<Long> chunk = LongStream
                        .rangeClosed(1, RandomUtils.nextInt(5, 10)) // Produz de 5 a 10 itens
                        .boxed().map(a -> a + offset) // Soma o offset
                        .collect(Collectors.toList());
        offset += chunk.size();
        logger.info("Produzido(s) mais " + chunk.size() + " item(ns)");
        sleep(10);
        return chunk;
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumido item " + item);
        sleep(10);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Produzido: %d \tConsumido: %d \tFila: %d \tProcessando: %d",
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()));
    }
}
