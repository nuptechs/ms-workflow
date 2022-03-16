package com.empresa.arquetipoService.business.features.batch.expirarOrdensServico;

import com.cloudsupport.business.batch.BaseBatch;
import com.cloudsupport.business.batch.BaseProducerConsumerBatch;
import com.cloudsupport.business.batch.Batch;
import com.cloudsupport.business.batch.RepeatStatus;
import org.apache.commons.lang3.ThreadUtils;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Batch
public class expirarOrdensServico1Batch extends BaseBatch {

    @Override
    protected RepeatStatus execute(String parameters, long sequence) {
        logger.info("Iteração " + sequence + " - Início");
        logger.info("Iteração " + sequence + " - Fim (" + sleep(1000) + "ms)" );

        if (sequence == 30)
            return RepeatStatus.FINISHED;

        return RepeatStatus.CONTINUABLE;
    }
}
