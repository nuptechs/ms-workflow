package dominio.arquetipo.services.jobs.exemplo2;

import cloudsupport.services.jobs.BaseBatchProducerConsumerJob;
import cloudsupport.services.jobs.Job;
import cloudsupport.services.jobs.JobParams;

import javax.inject.Inject;
import java.util.Collection;

/**
 * Exemplo de processo produtor-consumidor do tipo batch (processa um lote de itens):
 * <ol>
 *     <li>Primeiramente é produzida a lista de elementos a serem processados.</li>
 *     <li>Os itens são consumidos (processados) de maneira multithread.</li>
 *     <li>Após consumo de todos os itens, é executado o método de término.</li>
 * </ol>
 */
@Job
public class Exemplo2Job extends BaseBatchProducerConsumerJob<Long> {

    @Inject
    private Exemplo2Service service;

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
