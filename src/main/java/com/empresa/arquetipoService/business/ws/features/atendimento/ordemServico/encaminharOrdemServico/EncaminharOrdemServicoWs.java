package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.encaminharOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.encaminharOrdemServico.v1.EncaminharOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.encaminharOrdemServico.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;

@Ws("/atendimento/encaminharOrdemServico")
public class EncaminharOrdemServicoWs extends BaseWs {

    @Inject
    private EncaminharOrdemServicoServiceV1 serviceV1;

    @Operation(summary = "Atribui uma Ordem de Serviço para um Executor.")
    @PostMapping
    @ApiVersion(1)
    public void encaminhar(@RequestParam String protocolo,
                           @RequestBody ParamsV1 params) {
        serviceV1.encaminhar(protocolo, params);
    }
}
