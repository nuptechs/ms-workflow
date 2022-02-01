package com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.RetornoUid;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1.CadastrarExecutorServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.inject.Inject;

@Ws
@RequestMapping("/atendimento/cadastrarExecutor")
@Tag(name = "Atendimento - Executor")
public class CadastrarExecutorWs extends BaseWs {

    @Inject
    private CadastrarExecutorServiceV1 serviceV1;

    @Operation(summary = "Cadastra um Executor e retorna seu UID.",
            description = "Não é permitido cadastrar dois Executores com o mesmo nome.")
    @PostMapping
    @ApiVersion(1)
    public RetornoUid cadastrar1(@RequestBody ParamsV1 params) {
        return serviceV1.cadastrar(params);
    }
}
