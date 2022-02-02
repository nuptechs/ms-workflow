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
    public RetornoV1 pesquisar() {

        // Consulta
        List<RetornoExecutorV1> lista =
                findAll(Executor.class)
                .stream()
                .filter(executor -> executor.getDataInativacao() == null)
                .map(e -> new RetornoExecutorV1(
                        String.valueOf(e.getUid()),
                        e.getNome(),
                        e.getDataInativacao()))
                .collect(Collectors.toList());

        return new RetornoV1(lista);
    }
}
