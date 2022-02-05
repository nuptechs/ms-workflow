package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.atestarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.atestarOrdemServico.v1.AtestarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.atestarOrdemServico.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class AtestarOrdemServicoWs extends BaseWs {

    @Inject
    private AtestarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "Fecha uma Ordem de Serviço como atestada pelo fiscal.")
    public void atestar(@RequestBody ParamsV1 params) {
        serviceV1.atestar(params);
    }
}
