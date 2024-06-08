package dominio.arquetipo.services.web.ordemServico.gerarOrdemServico.v1;

import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class GerarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private GerarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Abre uma nova Ordem de Serviço.")
    public GerarOrdemServicoRetornoV1 gerar(@Valid @RequestBody GerarOrdemServicoParamsV1 params) {
        return serviceV1.gerar(params);
    }
}
