package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico5;

import com.cloudsupport.business.batch.BaseContinuousProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;
import org.apache.commons.lang3.RandomUtils;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class ExpirarOrdensServico5Batch extends BaseContinuousProducerConsumerBatch<Long> {

    private int offset = 0;

    protected ExpirarOrdensServico5Batch() {
        super(5);
    }

    @Override
    protected Collection<Long> produceChunk(String parameters) {
        Collection<Long> chunk = LongStream.rangeClosed(1, RandomUtils.nextInt(1, 10)) // Produz de 1 a 10 itens
                        .boxed()
                        .map(a -> a + offset) // Soma o offset
                        .collect(Collectors.toList());
        offset += chunk.size();
        logger.info("Produzindo mais " + chunk.size() + " item(ns)...");
        sleep(RandomUtils.nextInt(1000, 2000));
        return chunk;
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumindo item " + item);
        sleep(RandomUtils.nextInt(3000, 6000));
    }

    @Override
    protected void onStateChange(BatchState batchState) {
        logger.info(String.format("Evento %s - Produzido: %d - Consumido: %d - Fila: %d - Processando: %d",
                batchState.getBatchEvent().toString(),
                batchState.getCountItemsProduced(),
                batchState.getCountItemsConsumed(),
                batchState.getCurrentQueueSize(),
                batchState.getCurrentProcessingCount()));
    }
}
