package com.empresa.arquetipoService.business.features.job.atendimento.expirarOrdensServico7;

import com.cloudsupport.business.job.BaseContinuousProducerConsumerJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;
import org.apache.commons.lang3.RandomUtils;

import java.util.Collection;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/**
 * Exemplo de processo produtor-consumidor do tipo contínuo onde a produção pode
 * eventualmente retornar vazio. Nesse caso o evento 'onEmptyProduction' é chamado,
 * cuja implementação padrão na classe mãe é dormir (sleep) por 5 segundos.
 */
@Job
public class ExpirarOrdensServico7Job extends BaseContinuousProducerConsumerJob<Long> {

    private int offset = 0;

    protected ExpirarOrdensServico7Job() {
        super(2);
    }

    @Override
    protected Collection<Long> produceChunk(JobParams jobParams) {
        if (RandomUtils.nextInt(1, 10) <= 6) { // 60% de probabilidade
            logger.info("Produção vazia - o produtor irá dormir por 10s");
            return null; // Nulo ou lista vazia são equivalentes
        }
        Collection<Long> chunk = LongStream
                        .rangeClosed(1, RandomUtils.nextInt(5, 10)) // Produz de 5 a 10 itens
                        .boxed().map(a -> a + offset) // Soma o offset
                        .collect(Collectors.toList());
        offset += chunk.size();
        logger.info("Produzido(s) mais " + chunk.size() + " item(ns)");
        sleep(10);
        return chunk;
    }

    @Override
    protected void onEmptyProduction(JobParams jobParams) {
        sleep(10000L);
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
