package com.empresa.arquetipoService.business.ws.features.atendimento.executor.reativarExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.reativarExecutor.v1.ReativarExecutorServiceV1;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
@RequestMapping("/atendimento/reativarExecutor")
@Tag(name = "Atendimento - Executor")
public class ReativarExecutorWs extends BaseWs {

    @Inject
    private ReativarExecutorServiceV1 serviceV1;

    @Operation(summary = "Reativa um Executor, o que permite que ele possa ser vinculado a Ordens de Serviço.")
    @PostMapping
    @ApiVersion(1)
    public void reativar(@RequestParam Long uid) {
        serviceV1.reativar(uid);
    }
}
