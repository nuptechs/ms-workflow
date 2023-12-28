package empresa.arquetipo.business.features.ws.ordemServico.gerarOrdemServico.v1;

import cloudsupport.business.ws.BaseWs;
import cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

@Ws
public class GerarOrdemServicoWsV1 extends BaseWs {

    @Inject
    private GerarOrdemServicoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Abre uma nova Ordem de Serviço.")
    public GerarOrdemServicoRetornoV1 gerar(@RequestBody GerarOrdemServicoParamsV1 params) {
        return serviceV1.gerar(params);
    }
}
