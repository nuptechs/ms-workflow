package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico6;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;
import org.apache.commons.lang3.RandomUtils;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de processo produtor-consumidor do tipo contínuo:
 * <ul>
 *     <li>Uma quantidade de itens é produzida sempre que o tamanho da fila de processamento
 *         ficar abaixo de um "threshold".</li>
 *     <li>Os itens produzidos são adicionados na fila de processamento, que é do tipo FIFO.</li>
 *     <li>Os itens da fila são consumidos de maneira multithread.</li>
 *     <li>Esse processo numa termina por si só.</li>
 * </ul>
 */
@Job
public class ExpirarOrdensServico6Job extends BaseContinuousProducerConsumerJob<Long> {

    private int offset = 0;

    protected ExpirarOrdensServico6Job() {
        super(2);
    }

    @Override
    protected Collection<Long> produceChunk(JobParams jobParams) {
        Collection<Long> chunk = LongStream
                        .rangeClosed(1, RandomUtils.nextInt(5, 10)) // Produz de 5 a 10 itens
                        .boxed().map(a -> a + offset) // Soma o offset
                        .collect(Collectors.toList());
        offset += chunk.size();
        logger.info("Produzindo mais " + chunk.size() + " item(ns)...");
        sleep(RandomUtils.nextInt(1000, 2000));
        logger.info("Produção dos " + chunk.size() + " item(ns) concluída");
        return chunk;
    }

    @Override
    protected void consume(Long item) {
        logger.info("Consumindo item " + item);
        sleep(RandomUtils.nextInt(4000, 8000));
    }

    @Override
    protected void onStateChange(State state) {
        logger.info(String.format("Evento %-18s Produzido: %d \tConsumido: %d \tFila: %d \tProcessando: %d",
                state.getEvent().toString(),
                state.getCountItemsProduced(),
                state.getCountItemsConsumed(),
                state.getCurrentQueueSize(),
                state.getCurrentProcessingCount()));
    }
}
