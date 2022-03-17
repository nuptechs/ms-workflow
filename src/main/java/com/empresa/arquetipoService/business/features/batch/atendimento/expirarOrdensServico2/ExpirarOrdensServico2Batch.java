package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico2;

import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class ExpirarOrdensServico2Batch extends BaseProducerConsumerBatch<Long> {

    @Override
    protected Collection<Long> produceAll(String parameters) {
        return LongStream.rangeClosed(1, 20)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);
    }

    @Override
    protected void terminate(String parameters) {
        logger.info("Processamento concluído");
    }
}
