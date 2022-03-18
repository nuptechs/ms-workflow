package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico5;

import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobManager;
import com.cloudsupport.business.job.JobParams;
import org.apache.commons.lang3.RandomUtils;

import javax.inject.Inject;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com simulação da solicitação
 * de parada (Stop Request) durante o processamento.
 */
@Job
public class ExpirarOrdensServico5Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private JobManager jobManager;

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return LongStream.rangeClosed(1, 20).boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumo do item " + item);
        sleep(1000);

        boolean simularStop = RandomUtils.nextInt(0, 100) < 30;

        if (simularStop) {
            jobManager.requestStop(jobManager.getRunningJobs().keySet().iterator().next());
            logger.info("Processo recebeu pedido de stop durante o item " + item);
        }
    }
}
