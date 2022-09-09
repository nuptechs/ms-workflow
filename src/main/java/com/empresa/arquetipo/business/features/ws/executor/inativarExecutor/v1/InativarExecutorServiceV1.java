package com.empresa.arquetipo.business.features.ws.executor.inativarExecutor.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipo.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class InativarExecutorServiceV1 extends BaseService {

    @Transactional
    public void inativar(InativarExecutorParamsV1 params) {

        // Pesquisar o executor
        Executor executor = findByUid(Executor.class, params.getUid())
                .orElseThrow(() -> new BusinessException("Executor não encontrado"));

        // Altera
        if (executor.getDataInativacao() == null) {
            executor.setDataInativacao(OffsetDateTime.now());
            executor.merge();
        }
    }
}
