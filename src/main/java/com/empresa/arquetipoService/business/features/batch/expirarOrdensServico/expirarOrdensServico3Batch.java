package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico3Batch extends BaseProducerConsumerBatch<Long> {

    @Override
    protected Collection<Long> produce(String parameters) {
        return LongStream.rangeClosed(1, 30)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);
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
        long start = System.currentTimeMillis();
        try { // Simula um tempo de processamento
            Thread.sleep(1000); ///+(new Random()).nextInt(1));
        } catch (InterruptedException e) { }
        logger.info("Item "+item+" (" + (int)( 1.*(System.currentTimeMillis() - start)/1000.) + "s)" );
    }
}
