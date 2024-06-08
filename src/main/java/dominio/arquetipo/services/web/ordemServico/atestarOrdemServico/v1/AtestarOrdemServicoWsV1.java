package dominio.arquetipo.services.web.ordemServico.atestarOrdemServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class AtestarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private AtestarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como atestada pelo fiscal")
    @HasAuthority("atend:os:atestar")
    public void atestar(@Valid @RequestBody AtestarOrdemServicoParamsV1 params) {
        serviceV1.atestar(params);
    }
}
