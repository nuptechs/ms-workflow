package dominio.arquetipo.services.jobs.exemploBatch4;

import cloudsupport.services.BusinessException;
import cloudsupport.services.jobs.BaseBatchProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;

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
