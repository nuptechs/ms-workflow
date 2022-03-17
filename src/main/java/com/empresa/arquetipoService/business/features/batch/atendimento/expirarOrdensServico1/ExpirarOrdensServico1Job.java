package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico1;

import com.cloudsupport.business.job.BaseJob;
import com.cloudsupport.business.job.Job;
import com.cloudsupport.business.job.RepeatStatus;

@Job
public class ExpirarOrdensServico1Job extends BaseJob {

    @Override
    protected RepeatStatus execute(String parameters, long sequence) {
        logger.info("Iteração " + sequence);
        sleep(500);

        if (sequence == 20)
            return RepeatStatus.FINISHED;

        return RepeatStatus.CONTINUABLE;
    }
}
