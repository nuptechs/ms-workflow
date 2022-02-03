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

@Ws
public class RemoverExecutorWs extends BaseWs {

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "TODO - Remove definitivamente um Executor (se não houver histórico delee).")
    public void remover() {
        return;
    }
}
