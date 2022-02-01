package com.empresa.arquetipoService.business.ws.features.atendimento.executor.inativarExecutor;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.inativarExecutor.v1.InativarExecutorServiceV1;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
@RequestMapping("/atendimento/inativarExecutor")
@Tag(name = "Atendimento - Executor")
public class InativarExecutorWs extends BaseWs {

    @Inject
    private InativarExecutorServiceV1 serviceV1;

    @Operation(summary = "Inativa um Executor, para que ele não seja vinculado a Ordens de Serviço.")
    @PostMapping
    @ApiVersion(1)
    public void inativar(@RequestParam Long uid) {
        serviceV1.inativar(uid);
    }
}
