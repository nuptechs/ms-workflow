package dominio.arquetipo.services.web.executor.inativarExecutor.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import dominio.arquetipo.persistence.entities.Executor;
import dominio.arquetipo.persistence.entities.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class InativarExecutorServiceV1 extends BaseService {

    @Transactional
    public void inativar(InativarExecutorParamsV1 params) {

        // Pesquisa o executor
        Executor executor = findByUid(Executor.class, params.getUid())
                .orElseThrow(() -> new BusinessException("Executor não encontrado"));

        // Altera
        if (executor.getDataInativacao() == null) {
            executor.setDataInativacao(OffsetDateTime.now());
            executor.merge();
        }
    }
}
