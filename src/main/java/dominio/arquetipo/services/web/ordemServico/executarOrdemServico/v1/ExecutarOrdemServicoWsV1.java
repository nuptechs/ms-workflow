package dominio.arquetipo.services.web.ordemServico.executarOrdemServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class ExecutarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private ExecutarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Marca uma Ordem de Serviço como executada (atendida).")
    @HasAuthority("atend:os:executar")
    public void executar(@Valid @RequestBody ExecutarOrdemServicoParamsV1 params) {
        serviceV1.executar(params);
    }
}
