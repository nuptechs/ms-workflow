package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.pesquisarOrdensServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.pesquisarOrdensServico.v1.PesquisarOrdensServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.pesquisarOrdensServico.v1.RetornoV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws("/atendimento/pesquisarOrdensServico")
public class PesquisarOrdensServicoWs extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV1 serviceV1;

    @Operation(summary = "Lista as Ordens de Serviço.")
    @GetMapping
    @ApiVersion(1)
    public RetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
