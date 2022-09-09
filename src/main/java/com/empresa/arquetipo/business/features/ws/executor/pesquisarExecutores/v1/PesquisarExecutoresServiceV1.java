package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v1;

import com.cloudsupport.business.BaseService;
import com.empresa.arquetipo.persistence.entity.Executor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class PesquisarExecutoresServiceV1 extends BaseService {

    public PesquisarExecutoresRetornoV1 pesquisar() {
        return new PesquisarExecutoresRetornoV1(
                findAll(Executor.class)
                        .stream()
                        .map(executor -> new PesquisarExecutoresExecutorV1(
                                executor.getUid(),
                                executor.getNome(),
                                executor.getDataInativacao()
                        ))
                        .collect(Collectors.toList()));
    }
}
