package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarDetalhesOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarDetalhesOrdemServico.v1.PesquisarDetalhesOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarDetalhesOrdemServico.v1.RetornoV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
public class PesquisarDetalhesOrdemServicoWs extends BaseWs {

    @Inject
    private PesquisarDetalhesOrdemServicoServiceV1 serviceV1;

    @GetMapping
    @ApiVersion(1)
    @Operation(summary = "Obtém as informações de uma Ordem de Serviço.")
    public RetornoV1 pesquisar(@RequestParam String protocolo) {
        return serviceV1.pesquisar(protocolo);
    }
}
