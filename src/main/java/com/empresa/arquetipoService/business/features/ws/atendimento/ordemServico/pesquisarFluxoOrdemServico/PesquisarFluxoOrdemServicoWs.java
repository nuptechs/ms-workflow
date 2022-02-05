package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1.PesquisarFluxoOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1.RetornoV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarFluxoOrdemServicoWs extends BaseWs {

    @Inject
    private PesquisarFluxoOrdemServicoServiceV1 serviceV1;

    @GetMapping
    @ApiVersion(1)
    @Operation(summary = "Lista as possíveis transições de situação de OS.")
    public RetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
