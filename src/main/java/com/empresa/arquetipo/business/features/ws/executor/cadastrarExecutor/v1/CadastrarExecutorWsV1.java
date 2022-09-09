package com.empresa.arquetipo.business.features.ws.executor.cadastrarExecutor.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class CadastrarExecutorWsV1 extends BaseWs {

    @Inject
    private CadastrarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Cadastra um Executor e retorna seu UID.",
            description = "Não é permitido cadastrar dois Executores com o mesmo nome.")
    public Uid cadastrar(@RequestBody CadastrarExecutorParamsV1 params) {
        return serviceV1.cadastrar(params);
    }
}
