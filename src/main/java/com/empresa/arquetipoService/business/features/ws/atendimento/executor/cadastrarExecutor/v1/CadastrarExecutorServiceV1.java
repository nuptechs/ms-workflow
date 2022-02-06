package com.empresa.arquetipoService.business.features.ws.atendimento.executor.cadastrarExecutor.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.Uid;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CadastrarExecutorServiceV1 extends BaseService {

    @Transactional
    public Uid cadastrar(ParamsV1 params) {

        // Valida
        Long count = (Long) em()
                .createQuery("SELECT count(1) FROM Executor WHERE nome = :nome")
                .setParameter("nome", params.getNome())
                .getSingleResult();
        if (count > 0)
            throw new BusinessException("Executor já cadastrado.");

        // Cadastra
        Executor executor = new Executor();
        executor.setUid(UidGenerator.get().next());
        executor.setNome(params.getNome());
        executor.persist();
        return new Uid(executor.getUid());
    }
}
