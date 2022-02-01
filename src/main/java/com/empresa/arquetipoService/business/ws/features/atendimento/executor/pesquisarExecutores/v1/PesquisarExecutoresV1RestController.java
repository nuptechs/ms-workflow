package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import com.cloudsupport.business.ws.BaseRestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.inject.Inject;

@RestController
@RequestMapping("/v1/atendimento/pesquisarExecutores")
@Tag(name = "Atendimento - Executor")
public class PesquisarExecutoresV1RestController extends BaseRestController {

    @Inject
    private PesquisarExecutoresV1Service service;

    @Operation(summary = "Pesquisa Executores.")
    @GetMapping
    public PesquisarExecutoresV1OutDTO pesquisar(
            @RequestParam(required = false, defaultValue = "+nome")
            @Parameter(description = "Ordenação, no formato +campo|-campo")
            String ordem) {
        return service.pesquisar(ordem);
    }
}
