package dominio.arquetipo.services.web.ordemServico.cancelarOrdemServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CancelarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private CancelarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Finaliza uma Ordem de Serviço como cancelada pelo operador")
    @HasAuthority("atend:os:cancelar")
    public void cancelar(@Valid @RequestBody CancelarOrdemServicoParamsV1 params) {
        serviceV1.cancelar(params);
    }
}
