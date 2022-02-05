package com.empresa.arquetipoService.business.features.ws.atendimento.executor.pesquisarExecutores;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.executor.pesquisarExecutores.v1.PesquisarExecutoresServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.executor.pesquisarExecutores.v1.RetornoV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarExecutoresWs extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV1 serviceV1;

    @GetMapping
    @ApiVersion(1)
    @Operation(summary = "Lista os Executores ativos.")
    public RetornoV1 pesquisar1() {
        return serviceV1.pesquisar();
    }
}
