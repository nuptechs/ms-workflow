package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico4;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobManager;
import org.apache.commons.lang3.RandomUtils;

import javax.inject.Inject;
import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Job
public class ExpirarOrdensServico4Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private JobManager jobManager;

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
            jobManager.requestStop(jobManager.getRunningJobs().keySet().iterator().next());
            logger.info("Processo recebeu pedido de stop durante o item " + item);
        }

        if (simularBusinessException)
            throw new BusinessException("Mensagem negocial no item " + item);

        if (simularRuntimeException)
            throw new RuntimeException("Falha inesperada no item " + item);

        sleep(1000);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-25s Andamento: %d / %d \tErros negociais: %d]",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumedWithErrorHandled()));
    }

    @Override
    protected void onConsumerBusinessException(Long item, BusinessException ex) {
        logger.warn("Erro negocial do item " + item);
    }
}
