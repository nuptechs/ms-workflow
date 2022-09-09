package com.empresa.arquetipo.business.features.ws.executor.reativarExecutor.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class ReativarExecutorWsV1 extends BaseWs {

    @Inject
    private ReativarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Permite que novas OS possam ser encaminhadas para o Executor")
    public void reativar(@RequestBody ReativarExecutorParamsV1 params) {
        serviceV1.renativar(params);
    }
}
