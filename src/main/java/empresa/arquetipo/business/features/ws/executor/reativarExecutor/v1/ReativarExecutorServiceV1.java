package empresa.arquetipo.business.features.ws.executor.reativarExecutor.v1;

import cloudsupport.business.BaseService;
import cloudsupport.business.BusinessException;
import empresa.arquetipo.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReativarExecutorServiceV1 extends BaseService {

    @Transactional
    public void renativar(ReativarExecutorParamsV1 params) {

        // Pesquisar o executor
        Executor executor = findByUid(Executor.class, params.getUid())
                .orElseThrow(() -> new BusinessException("Executor não encontrado"));

        // Altera
        if (executor.getDataInativacao() != null) {
            executor.setDataInativacao(null);
            executor.merge();
        }
    }
}
