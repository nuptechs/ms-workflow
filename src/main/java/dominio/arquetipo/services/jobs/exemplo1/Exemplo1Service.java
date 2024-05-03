package dominio.arquetipo.services.jobs.exemplo1;

import cloudsupport.services.BaseService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class Exemplo1Service extends BaseService {

    @Transactional
    public void processar(Map<String, String> params, long sequence) {

        // Apenas emite um log
        logger.info("Job 1 processando iteração " + sequence +
                " com parâmetros " + StringUtils.join("; ", params));
    }
}
