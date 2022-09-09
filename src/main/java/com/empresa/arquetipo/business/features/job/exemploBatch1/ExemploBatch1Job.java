package com.empresa.arquetipo.business.features.job.exemploBatch1;

import com.cloudsupport.business.job.BaseJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.JobParams;
import com.cloudsupport.business.job.RepeatStatus;

import javax.inject.Inject;

/**
 * Exemplo de processo simples, iterado.
 * <p>
 * A iteração pode ser multithread, então cuidado com variáveis de classe.
 * </p>
 */
@Job
public class ExemploBatch1Job extends BaseJob {

    @Inject
    private ExemploBatch1Service service;

    @Override
    protected RepeatStatus execute(JobParams parameters, long sequence) {

        // Executa a lógica de negócio
        service.processar(sequence);

        if (sequence == 10) {
            return RepeatStatus.FINISHED;
        }
        return RepeatStatus.CONTINUABLE;
    }
}
