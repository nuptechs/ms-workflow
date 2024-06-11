package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.BaseService;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class Exemplo4Service extends BaseService {

    private int offset = 0;

    public void preparar() {
        // Simula um tempo de processamento
        logger.info("Job Exemplo4 preparando os dados...");
        try {
            Thread.sleep(3000 + (new Random()).nextInt(7000));
        }
        catch (Exception e) {}
    }

    public Collection<Long> produzir() {
        // Produz uma lista com certa probabilidade de produzir 0 itens
        Collection<Long> itens = LongStream.rangeClosed(1, RandomUtils.nextInt(0,5))
                .boxed()
                .map(i -> i + offset)
                .collect(Collectors.toList());
        offset += itens.size();
        logger.info("Job Exemplo4 produzindo mais " + itens.size() + " item(ns)...");
        return itens;
    }

    @Transactional
    public void consumir(Long item) {
        // Simula um tempo de processamento
        try {
            Thread.sleep(1000 + (new Random()).nextInt(7000));
        }
        catch (Exception e) {}
    }
}
