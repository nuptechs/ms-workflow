package com.empresa.arquetipoService.business.features.batch.atendimento.expirarOrdensServico1;

import com.cloudsupport.business.batch.BaseBatch;
import com.cloudsupport.business.batch.Batch;
import com.cloudsupport.business.batch.RepeatStatus;

@Batch
public class ExpirarOrdensServico1Batch extends BaseBatch {

    @Override
    protected RepeatStatus execute(String parameters, long sequence) {
        logger.info("Iteração " + sequence);
        sleep(500);

        if (sequence == 20)
            return RepeatStatus.FINISHED;

        return RepeatStatus.CONTINUABLE;
    }
}
