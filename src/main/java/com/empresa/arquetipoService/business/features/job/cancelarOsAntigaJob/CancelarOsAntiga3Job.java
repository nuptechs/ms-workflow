package com.empresa.arquetipoService.business.features.job.cancelarOsAntigaJob;

import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.job.BaseProducerConsumerJob;
import com.cloudsupport.business.job.Job;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Job
public class CancelarOsAntiga3Job extends BaseProducerConsumerJob<Long> {

    @Override
    protected Collection<Long> produce(String parameters) {
        return LongStream.rangeClosed(1, 20)
                .boxed().collect(Collectors.toList());
    }

    @Override
    protected void consume(Long item) {
        logger.info("Processando item " + item);
        processar(item);
    }

    @Override
    protected void terminate() {
        logger.info("Processamento concluído");
    }

    @Override
    protected void onStateChange(JobState jobState) {
        logger.info(String.format("Evento %s - Andamento %d / %d [erros: %d]",
                jobState.getJobEvent().toString(),
                jobState.getCountItemsConsumed(),
                jobState.getCountItemsProduced(),
                jobState.getCountItemsConsumedWithErrorHandled()));
    }

    @Override
    protected void onBusinessException(Long item, BusinessException ex) {
        logger.info("Erro negocial no item " + item);
    }

    private void processar(Long item) {
        // Simula erro, com probabilidade de 15%
        if ((new Random()).nextInt(100) < 15)
            throw new BusinessException("Mensagem negocial");

        try { // Simula um tempo de processamento entre 0,5 e 3s
            Thread.sleep(500+(new Random()).nextInt(2500));
        } catch (InterruptedException e) { }
    }
}
