package dominio.arquetipo.services.web.ordemServico.glosarOrdemServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class GlosarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private GlosarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como glosada pelo fiscal")
    @HasAuthority("atend:os:glosar")
    public void glosar(@Valid @RequestBody GlosarOrdemServicoParamsV1 params) {
        serviceV1.glosar(params);
    }
}
