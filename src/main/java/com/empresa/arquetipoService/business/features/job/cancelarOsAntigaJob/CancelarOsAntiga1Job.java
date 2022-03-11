package com.empresa.arquetipoService.business.features.job.cancelarOsAntigaJob;

import com.cloudsupport.business.job.BaseProducerConsumerJob;
import com.cloudsupport.business.job.Job;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Job
public class CancelarOsAntiga1Job extends BaseProducerConsumerJob<Long> {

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
