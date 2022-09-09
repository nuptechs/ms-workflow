package com.empresa.arquetipo.business.features.ws.ordemServico.gerarOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class GerarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private GerarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Abre uma nova Ordem de Serviço.")
    public void gerar(@RequestBody GerarOrdemServicoParamsV1 params) {
        serviceV1.gerar(params);
    }
}
