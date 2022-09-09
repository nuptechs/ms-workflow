package com.empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v2;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarOrdensServicoWsV2 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV2 serviceV2;

    @GetMapping
    @Operation(summary = "Lista todas as Ordens de Serviço (exemplo Java 7)")
    public PesquisarOrdensServicoRetornoV2 pesquisar2() {
        return serviceV2.pesquisar();
    }
}
