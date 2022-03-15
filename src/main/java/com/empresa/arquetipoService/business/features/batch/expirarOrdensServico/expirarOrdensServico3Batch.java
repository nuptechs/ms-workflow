package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico3Batch extends BaseProducerConsumerBatch<Long> {

    private Random r = new Random();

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
        logger.info(String.format("Evento %s - Andamento %d / %d [erros: %d]",
                batchState.getBatchEvent().toString(),
                batchState.getCountItemsConsumed(),
                batchState.getCountItemsProduced(),
                batchState.getCountItemsConsumedWithErrorHandled()));
    }

    @Override
    protected void onBusinessException(Long item, BusinessException ex) {
        logger.info("Erro negocial no item " + item);
    }

    private void processar(Long item) {
        // Simula erro, com probabilidade de 20%
        if (r.nextInt(100) < 20)
            throw new BusinessException("Mensagem negocial");

        try { // Simula um tempo de processamento entre 0,5 e 3s
            Thread.sleep(500+r.nextInt(2500));
        } catch (InterruptedException e) { }
    }
}
