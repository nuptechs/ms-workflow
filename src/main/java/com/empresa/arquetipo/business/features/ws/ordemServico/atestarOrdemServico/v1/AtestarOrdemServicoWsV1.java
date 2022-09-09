package com.empresa.arquetipo.business.features.ws.ordemServico.atestarOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class AtestarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private AtestarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como atestada pelo fiscal")
    public void atestar(@RequestBody AtestarOrdemServicoParamsV1 params) {
        serviceV1.atestar(params);
    }
}
