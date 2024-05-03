package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.BusinessException;
import cloudsupport.services.jobs.BaseBatchProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch com tratamento de
 * BusinessException lançado pelo consumidor.
 */
@Job
public class Exemplo4Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private Exemplo4Service service;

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
        logger.warn("Job 4 teve erro negocial tratado relativo ao item " + item);
    }

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Job 4 concluído");
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Job 4 evento %-25s andamento: %d / %d (%d com erro negocial)",
                state.getEvent().toString(),
                state.getCountItemsConsumed(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumedWithErrorHandled()
        ));
    }
}
