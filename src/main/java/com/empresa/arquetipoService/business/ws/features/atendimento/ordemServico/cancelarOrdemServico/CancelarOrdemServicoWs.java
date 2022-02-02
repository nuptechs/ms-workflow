package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1.CancelarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws("/atendimento/cancelarOrdemServico")
public class CancelarOrdemServicoWs extends BaseWs {

    @Inject
    private CancelarOrdemServicoServiceV1 serviceV1;

    @Operation(summary = "Cancela uma Ordem de Serviço.")
    @PostMapping
    @ApiVersion(1)
    public void cancelar(@RequestParam String protocolo,
                         @RequestBody ParamsV1 params) {
        serviceV1.cancelar(protocolo, params);
    }
}
