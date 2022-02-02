package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.gerarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.gerarOrdemServico.v1.GerarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.gerarOrdemServico.v1.ParamsV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.gerarOrdemServico.v1.RetornoV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws("/atendimento/gerarOrdemServico")
public class GerarOrdemServicoWs extends BaseWs {

    @Inject
    private GerarOrdemServicoServiceV1 serviceV1;

    @Operation(summary = "Abre uma nova Ordem de Serviço.")
    @PostMapping
    @ApiVersion(1)
    public RetornoV1 gerar(@RequestBody ParamsV1 params) {
        return serviceV1.gerar(params);
    }
}
