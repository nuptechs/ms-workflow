package com.empresa.arquetipoService.business.features.ws.atendimento.executor.removerExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class RemoverExecutorWs extends BaseWs {

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "TODO - Remove definitivamente um Executor (se não houver histórico delee).")
    public void remover() {
        return;
    }
}
