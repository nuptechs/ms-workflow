package com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.RetornoUid;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CadastrarExecutorServiceV1 extends BaseFeatureService {

    @Transactional
    public RetornoUid cadastrar(ParamsV1 input) {

        // Valida
        Long count = (Long) em()
                .createQuery("SELECT count(1) FROM Executor WHERE nome = :nome")
                .setParameter("nome", input.getNome())
                .getSingleResult();
        if (count > 0)
            throw new BusinessException("Executor já cadastrado.");

        // Cadastra
        Executor executor = new Executor();
        executor.setUid(UidGenerator.get().next());
        executor.setNome(input.getNome());
        executor.persist();
        return new RetornoUid(executor.getUid());
    }
}
