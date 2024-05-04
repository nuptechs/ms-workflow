package dominio.arquetipo.services.jobs.exemplo4;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import org.apache.commons.lang3.RandomUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

@Service
public class Exemplo4Service extends BaseService {

    public Collection<Long> produzir() {
        return LongStream.rangeClosed(1, 10).boxed().collect(Collectors.toList());
    }

    @Transactional
    public void consumir(Long item) {
        logger.info("Job Exemplo4 consumindo item " + item + "...");

        // Simula um erro de BusinessException com probabilidade de 40%
        boolean simularBusinessException = RandomUtils.nextInt(0, 100) < 40;
        if (simularBusinessException)
            throw new BusinessException("Job Exemplo4 obteve erro negocial ao consumir item " + item);

        // Simula um tempo de processamento
        try {
            Thread.sleep(100 + (new Random()).nextInt(3900));
        }
        catch (Exception e) {}
    }
}
