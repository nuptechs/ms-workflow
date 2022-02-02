package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.glosarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1.CancelarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.glosarOrdemServico.v1.GlosarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.glosarOrdemServico.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws("/atendimento/glosarOrdemServico")
public class GlosarOrdemServicoWs extends BaseWs {

    @Inject
    private GlosarOrdemServicoServiceV1 serviceV1;

    @Operation(summary = "Fecha uma Ordem de Serviço como glosada pelo fiscal.")
    @PostMapping
    @ApiVersion(1)
    public void glosar(@RequestParam String protocolo,
                       @RequestBody ParamsV1 params) {
        serviceV1.glosar(protocolo, params);
    }
}
