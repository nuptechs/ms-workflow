package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico1Batch extends BaseProducerConsumerBatch<Long> {

    @Override
    protected Collection<Long> produce(String parameters) {
        return LongStream.rangeClosed(1, 20)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Processando item " + item);
    }
}
