package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v1.DetalharOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v1.RetornoV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v2.DetalharOrdemServicoServiceV2;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v2.RetornoV2;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class DetalharOrdemServicoWs extends BaseWs {

    @Inject
    private DetalharOrdemServicoServiceV1 serviceV1;
    @Inject
    private DetalharOrdemServicoServiceV2 serviceV2;

    @GetMapping
    @ApiVersion(1)
    @Operation(summary = "Obtém as informações de uma Ordem de Serviço.")
    public RetornoV1 pesquisar1(@RequestParam String protocolo) {
        return serviceV1.pesquisar(protocolo);
    }

    @GetMapping
    @ApiVersion(2)
    @Operation(summary = "Obtém as informações de uma Ordem de Serviço, com maior detalhamento.")
    public RetornoV2 pesquisar2(@RequestParam String protocolo) {
        return serviceV2.pesquisar(protocolo);
    }
}
