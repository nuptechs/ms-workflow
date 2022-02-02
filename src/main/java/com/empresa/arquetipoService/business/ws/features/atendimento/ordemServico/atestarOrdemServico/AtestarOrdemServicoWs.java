package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.atestarOrdemServico;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.atestarOrdemServico.v1.AtestarOrdemServicoServiceV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.atestarOrdemServico.v1.ParamsV1;
import com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1.CancelarOrdemServicoServiceV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.inject.Inject;
import java.math.BigDecimal;

@Ws("/atendimento/atestarOrdemServico")
public class AtestarOrdemServicoWs extends BaseWs {

    @Inject
    private AtestarOrdemServicoServiceV1 serviceV1;

    @Operation(summary = "Fecha uma Ordem de Serviço como atestada pelo fiscal.")
    @PostMapping
    @ApiVersion(1)
    public void atestar(@RequestParam String protocolo,
                        @RequestBody ParamsV1 params) {
        serviceV1.atestar(protocolo, params);
    }
}
