package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v2;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1.RetornoExecutorV1;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PesquisarExecutoresServiceV2 extends BaseFeatureService {

    @Transactional
    public RetornoV2 pesquisar(String ordem) {

        // Ordenação
        String orderBy = ordem.substring(1);
        boolean orderAsc = "+".equals(ordem.charAt(0));

        // Consulta
        List<RetornoExecutorV2> lista =
                findAll(Executor.class, orderBy, orderAsc)
                .stream()
                .map(e -> new RetornoExecutorV2(
                        String.valueOf(e.getUid()),
                        e.getNome(),
                        e.getDataInativacao()))
                .collect(Collectors.toList());

        return new RetornoV2(lista);
    }
}
