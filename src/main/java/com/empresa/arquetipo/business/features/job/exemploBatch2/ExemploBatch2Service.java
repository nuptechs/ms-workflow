package com.empresa.arquetipo.business.features.job.exemploBatch2;

import com.cloudsupport.business.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class ExemploBatch2Service extends BaseService {

    public Collection<Long> produzir() {
        return LongStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
    }

    @Transactional
    public void consumir(Long item) {
        logger.info("Consumindo item " + item + "...");

        // Simula um tempo de processamento
        try {
            Thread.sleep(100 + (new Random()).nextInt(1900));
        }
        catch (Exception e) {}
    }
}
