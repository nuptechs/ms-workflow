package dominio.arquetipo.services.jobs.exemplo3;

import cloudsupport.services.BusinessException;
import cloudsupport.services.jobs.BaseProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;
import jakarta.inject.Inject;

import java.util.Collection;

/**
 * <p>Exemplo de processo produtor-consumidor que trata BusinessException lançado pelo
 * consumidor. Nesse caso, como o erro é tratado, o processo continua consumindo os
 * demais itens produzidos. Foi implementado o evento onStateChange para fazer log
 * do andamento e exemplificar esse recurso.</p>
 */
@Job
public class Exemplo3Job extends BaseProducerConsumerJob<Long> {

    @Inject
    private Exemplo3Service service;

    // Fixa a quantidade de threads
    @Override
    protected Integer concurrency() {
        return 5;
    }

    @Override
    protected Collection<Long> produce(JobParams jobParams) {
        return service.produzir();
    }

    @Override
    protected void consume(Long item) {
        service.consumir(item);
    }

    // O batch não para se o BusinessException for tratado
    @Override
    protected void onConsumerBusinessException(Long item, BusinessException ex) {
        logger.warn("Job Exemplo3 teve erro negocial tratado relativo ao item " + item);
    }

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Job Exemplo3 concluído");
    }

    @Override
    protected void onStateChange(State state) {
        if (state.getEvent() == Event.ITEM_CONSUMED) {
            logger.info(String.format("Job Exemplo3 evento %-25s andamento: %d / %d (%d com erro negocial)",
                    state.getEvent().toString(),
                    state.getCountItemsConsumed(),
                    state.getCountItemsProduced(),
                    state.getCountItemsConsumedWithErrorHandled()
            ));
        }
    }
}
