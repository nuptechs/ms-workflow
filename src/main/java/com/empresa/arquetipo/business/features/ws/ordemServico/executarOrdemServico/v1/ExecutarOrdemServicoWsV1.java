package com.empresa.arquetipo.business.features.ws.ordemServico.executarOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class ExecutarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private ExecutarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Marca uma Ordem de Serviço como executada (atendida).")
    public void executar(@RequestBody ExecutarOrdemServicoParamsV1 params) {
        serviceV1.executar(params);
    }
}
