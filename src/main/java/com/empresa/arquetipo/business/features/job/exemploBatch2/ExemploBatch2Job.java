package com.empresa.arquetipo.business.features.job.exemploBatch2;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch:
 * <ol>
 *     <li>Primeiramente é produzida a lista de elementos a serem processados (consumidos).</li>
 *     <li>Os itens são consumidos de maneira multithread.</li>
 *     <li>Após consumo de todos os itens, é executado o método de término.</li>
 * </ol>
 */
@Job
public class ExemploBatch2Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private ExemploBatch2Service service;

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Processamento concluído");
    }
}
