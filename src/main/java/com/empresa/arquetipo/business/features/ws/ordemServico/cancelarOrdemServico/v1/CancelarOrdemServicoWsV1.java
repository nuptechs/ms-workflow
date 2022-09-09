package com.empresa.arquetipo.business.features.ws.ordemServico.cancelarOrdemServico.v1;

import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class CancelarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private CancelarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como cancelada pelo operador")
    public void cancelar(@RequestBody CancelarOrdemServicoParamsV1 params) {
        serviceV1.cancelar(params);
    }
}
