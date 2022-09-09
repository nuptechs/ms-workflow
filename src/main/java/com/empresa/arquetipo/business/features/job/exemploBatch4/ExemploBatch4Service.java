package com.empresa.arquetipo.business.features.job.exemploBatch4;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class ExemploBatch4Service extends BaseService {

    public Collection<Long> produzir() {
        return LongStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
    }

    @Transactional
    public void consumir(Long item) {
        logger.info("Consumindo item " + item + "...");

        // Simula um erro de BusinessException com probabilidade de 40%
        boolean simularBusinessException = RandomUtils.nextInt(0, 100) < 40;
        if (simularBusinessException)
            throw new BusinessException("Erro negocial ao consumir item " + item);

        // Simula um tempo de processamento
        try {
            Thread.sleep(100 + (new Random()).nextInt(3900));
        }
        catch (Exception e) {}
    }
}
