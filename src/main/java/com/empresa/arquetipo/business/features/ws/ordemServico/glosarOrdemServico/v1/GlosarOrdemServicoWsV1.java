package com.empresa.arquetipo.business.features.ws.ordemServico.glosarOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class GlosarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private GlosarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como glosada pelo fiscal")
    public void glosar(@RequestBody GlosarOrdemServicoParamsV1 params) {
        serviceV1.glosar(params);
    }
}
