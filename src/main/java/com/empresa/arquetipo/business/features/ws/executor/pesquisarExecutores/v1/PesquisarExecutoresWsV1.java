package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarExecutoresWsV1 extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Lista todos os Executores")
    public PesquisarExecutoresRetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
