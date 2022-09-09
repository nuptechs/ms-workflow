package com.empresa.arquetipo.business.features.job.exemploBatch5;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.job.JobManager;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class ExemploBatch5Service extends BaseService {

    @Inject
    private JobManager jobManager;

    public Collection<Long> produzir() {
        return LongStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
    }

    @Transactional
    public void consumir(Long item) {
        logger.info("Consumindo item " + item + "...");

        // Simula que alguma classe solicitou a parada do batch
        boolean simularStop = RandomUtils.nextInt(0, 100) < 30;
        if (simularStop) {
            jobManager.requestStop(jobManager.getRunningJobs().keySet().iterator().next());
            logger.info("Processo recebeu pedido de stop durante o item " + item);
        }

        // Simula um tempo de processamento
        try {
            Thread.sleep(100 + (new Random()).nextInt(3900));
        }
        catch (Exception e) {}
    }
}
