package com.empresa.arquetipo.business.features.ws.executor.inativarExecutor.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class InativarExecutorWsV1 extends BaseWs {

    @Inject
    private InativarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Inativa um Executor para o mesmo não possa ser vinculado em novas OS",
            description = "As OSs que já estavam encaminhadas para o Executor não sofrerão impacto.")
    public void inativar(@RequestBody InativarExecutorParamsV1 params) {
        serviceV1.inativar(params);
    }
}
