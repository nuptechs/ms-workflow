package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.empresa.arquetipoService.persistence.entity.Executor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PesquisarExecutoresServiceV1 extends BaseFeatureService {

    @Transactional
    public RetornoV1 pesquisar(String ordem) {

        // Ordenação
        String orderBy = ordem.substring(1);
        boolean orderAsc = "+".equals(ordem.charAt(0));

        // Consulta
        List<RetornoExecutorV1> lista =
                findAll(Executor.class, orderBy, orderAsc)
                .stream()
                .filter(executor -> executor.getDataInativacao() == null)
                .map(e -> new RetornoExecutorV1(e.getNome(), e.getDataInativacao()))
                .collect(Collectors.toList());

        return new RetornoV1(lista);
    }
}
