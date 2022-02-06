package com.empresa.arquetipoService.business.features.ws.atendimento.executor.inativarExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.executor.inativarExecutor.v1.InativarExecutorServiceV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class InativarExecutorWs extends BaseWs {

    @Inject
    private InativarExecutorServiceV1 serviceV1;

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "Inativa um Executor, para que ele não seja vinculado a Ordens de Serviço.")
    public void inativar(@RequestBody Uid uid) {
        serviceV1.inativar(uid.getUid());
    }
}
