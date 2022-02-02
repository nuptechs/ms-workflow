package com.empresa.arquetipoService.business.ws.features.atendimento.executor.removerExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1.CadastrarExecutorServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.cadastrarExecutor.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws("/atendimento/removerExecutor")
public class RemoverExecutorWs extends BaseWs {

    @Operation(summary = "TODO - Remove um Executor. Essa operação não poderá ser desfeita.")
    @PostMapping
    @ApiVersion(1)
    public void remover1() {
        return;
    }
}
