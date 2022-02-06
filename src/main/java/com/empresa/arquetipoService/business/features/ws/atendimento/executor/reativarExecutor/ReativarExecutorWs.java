package com.empresa.arquetipoService.business.features.ws.atendimento.executor.reativarExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.executor.reativarExecutor.v1.ReativarExecutorServiceV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class ReativarExecutorWs extends BaseWs {

    @Inject
    private ReativarExecutorServiceV1 serviceV1;

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "Reativa um Executor, para que ele possa ser vinculado a Ordens de Serviço.")
    public void reativar(@RequestBody Uid uid) {
        serviceV1.reativar(uid.getUid());
    }
}
