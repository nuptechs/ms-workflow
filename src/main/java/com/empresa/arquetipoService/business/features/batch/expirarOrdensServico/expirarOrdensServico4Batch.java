package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;
import com.cloudsupport.business.batch.BatchManager;

import javax.inject.Inject;
import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico4Batch extends BaseProducerConsumerBatch<Long> {

    @Inject
    private BatchManager batchManager;

    private Random r = new Random();

    @Override
    protected Collection<Long> produce(String parameters) {
        return LongStream.rangeClosed(1, 20)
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
        logger.info(String.format("Evento %s - Andamento %d / %d [erros: %d]",
                batchState.getBatchEvent().toString(),
                batchState.getCountItemsConsumed(),
                batchState.getCountItemsProduced(),
                batchState.getCountItemsConsumedWithErrorHandled()));
    }

    @Override
    protected void onBusinessException(Long item, BusinessException ex) {
        logger.warn("Erro negocial no item " + item);
    }

    private void processar(Long item) {
        boolean simularStop = (r.nextInt(100) < 20);
        boolean simularException = (r.nextInt(100) < 20);
        boolean simularRuntimeException = (r.nextInt(100) < 0);

        if (simularStop)
            batchManager.requestStop(batchManager.getRunningBatches().keySet().iterator().next());

        if (simularException && !simularRuntimeException)
            throw new BusinessException("Mensagem negocial");

        if (simularException && simularRuntimeException)
            throw new RuntimeException("Falha inesperada no consumo do item " + item);

        try { // Simula um tempo de processamento entre 0,5 e 3s
            Thread.sleep(100+r.nextInt(500));
        } catch (InterruptedException e) { }
    }
}
