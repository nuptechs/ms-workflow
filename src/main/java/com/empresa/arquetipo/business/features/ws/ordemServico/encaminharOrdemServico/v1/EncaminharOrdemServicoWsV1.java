package com.empresa.arquetipo.business.features.ws.ordemServico.encaminharOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class EncaminharOrdemServicoWsV1 extends BaseWs {

    @Inject
    private EncaminharOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Encaminha uma Ordem de Serviço para um Executor")
    public void encaminhar(@RequestBody EncaminharOrdemServicoParamsV1 params) {
        serviceV1.encaminhar(params);
    }
}
