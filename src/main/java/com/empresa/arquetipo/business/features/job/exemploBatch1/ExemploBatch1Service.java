package com.empresa.arquetipo.business.features.job.exemploBatch1;

import com.cloudsupport.business.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExemploBatch1Service extends BaseService {

    @Transactional
    public void processar(long sequence) {
        logger.info("Processando item " + sequence + "...");
    }
}
