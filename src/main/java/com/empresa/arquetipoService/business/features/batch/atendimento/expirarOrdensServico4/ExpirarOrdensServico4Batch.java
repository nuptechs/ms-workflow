package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico4;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;
import com.cloudsupport.business.batch.BatchManager;
import org.apache.commons.lang3.RandomUtils;

import javax.inject.Inject;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class ExpirarOrdensServico4Batch extends BaseProducerConsumerBatch<Long> {

    @Inject
    private BatchManager batchManager;

    @Override
    protected Collection<Long> produceAll(String parameters) {
        return LongStream.rangeClosed(1, 20)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);

        boolean simularStop = RandomUtils.nextInt(0, 100) < 30;
        boolean simularBusinessException = RandomUtils.nextInt(0, 100) < 0;
        boolean simularRuntimeException = RandomUtils.nextInt(0, 100) < 0;

        if (simularStop) {
            batchManager.requestStop(batchManager.getRunningBatches().keySet().iterator().next());
            logger.info("Processo recebeu pedido de stop durante o item " + item);
        }

        if (simularBusinessException)
            throw new BusinessException("Mensagem negocial no item " + item);

        if (simularRuntimeException)
            throw new RuntimeException("Falha inesperada no item " + item);

        sleep(1000);
    }

    @Override
    protected void onStateChange(BatchState batchState) {
        logger.info(String.format("Evento %s - Andamento %d / %d [erros negociais: %d]",
                batchState.getBatchEvent().toString(),
                batchState.getCountItemsConsumed(),
                batchState.getCountItemsProduced(),
                batchState.getCountItemsConsumedWithErrorHandled()));
    }

    @Override
    protected void onConsumerBusinessException(Long item, BusinessException ex) {
        logger.warn("Erro negocial do item " + item);
    }
}
