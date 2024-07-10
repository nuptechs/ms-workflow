package dominio.arquetipo.services.jobs.exemplo2;

import cloudsupport.services.jobs.BaseProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;
import jakarta.inject.Inject;

import java.util.Collection;

/**
 * <p>Exemplo de processo produtor-consumidor:</p>
 *
 * <ol>
 *     <li>Primeiramente é produzida a lista de elementos a serem processados.</li>
 *     <li>Os itens são consumidos de maneira multithread.</li>
 *     <li>Após consumo de todos os itens, é executado o método de término.</li>
 * </ol>
 */
@Job
public class Exemplo2Job extends BaseProducerConsumerJob<Long> {

    @Inject
    private Exemplo2Service service;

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

    @Override
    protected void terminate(JobParams jobParams) {
        logger.info("Job Exemplo2 concluído");
    }
}
