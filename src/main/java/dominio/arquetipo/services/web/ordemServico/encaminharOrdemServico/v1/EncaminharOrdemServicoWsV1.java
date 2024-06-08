package dominio.arquetipo.services.web.ordemServico.encaminharOrdemServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class EncaminharOrdemServicoWsV1 extends BaseWs {

    @Inject
    private EncaminharOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Encaminha uma Ordem de Serviço para um Executor")
    @HasAuthority("atend:os:encaminhar")
    public void encaminhar(@Valid @RequestBody EncaminharOrdemServicoParamsV1 params) {
        serviceV1.encaminhar(params);
    }
}
