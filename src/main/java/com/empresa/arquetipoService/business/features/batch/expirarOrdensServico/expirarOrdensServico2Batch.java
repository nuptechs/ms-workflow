package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico2Batch extends BaseProducerConsumerBatch<Long> {

    @Override
    protected Collection<Long> produce(String parameters) {
        return LongStream.rangeClosed(1, 20)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Processando item " + item);
        processar(item);
    }

    @Override
    protected void terminate() {
        logger.info("Processamento concluído");
    }

    @Override
    protected void onStateChange(BatchState batchState) {
        logger.info(String.format("Evento %s - Andamento %d / %d",
                batchState.getBatchEvent().toString(),
                batchState.getCountItemsConsumed(),
                batchState.getCountItemsProduced()));
    }

    private void processar(Long item) {
        try { // Simula um tempo de processamento entre 0,5 e 3s
            Thread.sleep(500+(new Random()).nextInt(2500));
        } catch (InterruptedException e) { }
    }
}
