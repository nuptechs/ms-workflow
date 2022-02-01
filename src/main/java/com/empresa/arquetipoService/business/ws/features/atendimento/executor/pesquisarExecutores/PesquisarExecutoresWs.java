package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1.PesquisarExecutoresServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1.RetornoV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v2.PesquisarExecutoresServiceV2;
import com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v2.RetornoV2;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws
@RequestMapping("/atendimento/pesquisarExecutores")
@Tag(name = "Atendimento - Executor")
public class PesquisarExecutoresWs extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV1 serviceV1;

    @Inject
    private PesquisarExecutoresServiceV2 serviceV2;

    @Operation(summary = "Pesquisa Executores ativos.")
    @GetMapping
    @ApiVersion(1)
    public RetornoV1 pesquisar1(
            @RequestParam(required = false, defaultValue = "+nome")
            @Parameter(description = "Ordenação, no formato +campo|-campo")
            String ordem) {
        return serviceV1.pesquisar(ordem);
    }

    @Operation(summary = "Pesquisa todos os Executores.")
    @GetMapping
    @ApiVersion(2)
    public RetornoV2 pesquisar2(
            @RequestParam(required = false, defaultValue = "+nome")
            @Parameter(description = "Ordenação, no formato +campo|-campo")
                    String ordem) {
        return serviceV2.pesquisar(ordem);
    }
}
