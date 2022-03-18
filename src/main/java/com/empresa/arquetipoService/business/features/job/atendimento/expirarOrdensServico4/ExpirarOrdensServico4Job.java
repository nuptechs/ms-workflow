package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico4;

import com.cloudsupport.business.BusinessException;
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
 * Exemplo de processo produtor-consumidor do tipo batch com simulação de fluxos de erro,
 * incluindo tratamento de BusinessException lançado pelo consumidor.
 */
@Job
public class ExpirarOrdensServico4Job extends BaseBatchProducerConsumerJob<Long> {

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

        boolean simularBusinessException = RandomUtils.nextInt(0, 100) < 0;
        boolean simularRuntimeException = RandomUtils.nextInt(0, 100) < 0;

        if (simularBusinessException)
            throw new BusinessException("Mensagem negocial no item " + item);

        if (simularRuntimeException)
            throw new RuntimeException("Falha inesperada no item " + item);
    }

    @Override
    protected void onConsumerBusinessException(Long item, BusinessException ex) {
        logger.warn("Erro negocial do item " + item);
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-25s Andamento: %d / %d \tErros negociais: %d]",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumedWithErrorHandled()));
    }
}
