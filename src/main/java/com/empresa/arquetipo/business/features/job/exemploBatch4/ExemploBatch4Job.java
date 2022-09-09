package com.empresa.arquetipo.business.features.job.exemploBatch4;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.job.BaseBatchProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com tratamento de
 * BusinessException lançado pelo consumido.
 */
@Job
public class ExemploBatch4Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private ExemploBatch4Service service;

    @Override
    protected Collection<Long> produceAll(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    // O batch não para se o BusinessException for tratado
    @Override
    protected void onConsumerBusinessException(Long item, BusinessException ex) {
        logger.warn("Erro negocial tratado relativo ao item " + item);
    }

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Processo concluído");
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-25s Andamento: %d / %d (%d com erro negocial)",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumedWithErrorHandled()
        ));
    }
}
