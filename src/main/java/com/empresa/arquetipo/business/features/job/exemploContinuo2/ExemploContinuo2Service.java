package com.empresa.arquetipo.business.features.job.exemploContinuo2;

import com.cloudsupport.business.BaseService;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class ExemploContinuo2Service extends BaseService {

    private int offset = 0;

    public Collection<Long> produzirMais() {
        if (RandomUtils.nextInt(1, 10) <= 6) { // 60% de probabilidade
            logger.info("Produção vazia - o produtor irá dormir por 10s");
            return null; // Nulo ou lista vazia são equivalentes
        }
        Collection<Long> itens = LongStream.rangeClosed(1, RandomUtils.nextInt(5,10))
                .boxed()
                .map(i -> i + offset)
                .collect(Collectors.toList());
        offset += itens.size();
        logger.info("Produzindo mais " + itens.size() + " item(ns)...");
        return itens;
    }

    @Transactional
    public void consumir(Long item) {
        logger.info("Consumindo item " + item + "...");

        // Simula um tempo de processamento
        try {
            Thread.sleep(100 + (new Random()).nextInt(3900));
        }
        catch (Exception e) {}
    }
}
