package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico5;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import org.apache.commons.lang3.RandomUtils;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Job
public class ExpirarOrdensServico5Job extends BaseContinuousProducerConsumerJob<Long> {

    private int offset = 0;

    protected ExpirarOrdensServico5Job() {
        super(2);
    }

    @Override
    protected Collection<Long> produceChunk(String parameters) {
        if (RandomUtils.nextInt(1, 6) <= 1) {
            logger.info("Sem itens para produzir");
            return null;
        }
        Collection<Long> chunk = LongStream.rangeClosed(1, RandomUtils.nextInt(1, 6)) // Produz de 1 a 6 itens
                        .boxed()
                        .map(a -> a + offset) // Soma o offset
                        .collect(Collectors.toList());
        offset += chunk.size();
        logger.info("Produzindo mais " + chunk.size() + " item(ns)...");
        sleep(RandomUtils.nextInt(1000, 2000));
        //sleep(50);
        return chunk;
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumindo item " + item);
        sleep(RandomUtils.nextInt(4000, 8000));
        //sleep(50);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-18s Produzido: %d \tConsumido: %d \tFila: %d \tProcessando: %d",
                state.getEvent().toString(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()));
    }
}
