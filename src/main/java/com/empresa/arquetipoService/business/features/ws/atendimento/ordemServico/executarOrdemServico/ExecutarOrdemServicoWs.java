package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.executarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.executarOrdemServico.v1.ExecutarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.executarOrdemServico.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class ExecutarOrdemServicoWs extends BaseWs {

    @Inject
    private ExecutarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "Marca uma Ordem de Serviço como executada (atendida).")
    public void executar(@RequestParam String protocolo,
                         @RequestBody ParamsV1 params) {
        serviceV1.executar(protocolo, params);
    }
}
