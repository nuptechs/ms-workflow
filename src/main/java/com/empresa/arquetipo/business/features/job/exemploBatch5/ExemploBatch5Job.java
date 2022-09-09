package com.empresa.arquetipo.business.features.job.exemploBatch5;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com simulação da solicitação
 * de parada (Stop Request) durante o processamento.
 */
@Job
public class ExemploBatch5Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private ExemploBatch5Service service;

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }
}
