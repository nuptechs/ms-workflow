package com.empresa.arquetipoService.business.features.ws.atendimento.executor.reativarExecutor.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReativarExecutorServiceV1 extends BaseFeatureService {

    @Transactional
    public void reativar(Long uid) {

        // Consulta
        Executor executor = findByUid(Executor.class, uid)
                .orElseThrow(() -> new BusinessException("Executor não encontrado."));

        // Altera
       if (executor.getDataInativacao() != null) {
           executor.setDataInativacao(null);
           executor.merge();
       }
    }
}
