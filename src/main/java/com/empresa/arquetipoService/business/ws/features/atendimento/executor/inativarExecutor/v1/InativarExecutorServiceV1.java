package com.empresa.arquetipoService.business.ws.features.atendimento.executor.inativarExecutor.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class InativarExecutorServiceV1 extends BaseFeatureService {

    @Transactional
    public void inativar(Long uid) {

        // Consulta
        Executor executor = findByUid(Executor.class, uid);
        if (executor == null)
            throw new BusinessException("Executor não encontrado");

        // Altera
       if (executor.getDataInativacao() == null) {
           executor.setDataInativacao(OffsetDateTime.now());
           executor.merge();
       }
    }
}
