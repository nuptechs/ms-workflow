package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico2;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de processo produtor-consumidor do tipo batch:
 * <ol>
 *     <li>Primeiramente é produzida a lista de elementos a serem processados (consumidos).</li>
 *     <li>Os itens são consumidos de maneira multithread.</li>
 *     <li>Após consumo de todos os itens, é executado o método de término.</li>
 * </ol>
 */
@Job
public class ExpirarOrdensServico2Job extends BaseBatchProducerConsumerJob<Long> {

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return LongStream.rangeClosed(1, 20).boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);
    }

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Processamento concluído");
    }
}
