package empresa.arquetipo.business.features.ws.ordemServico.pesquisarOrdensServico.v1;

import cloudsupport.business.ws.BaseWs;
import cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarOrdensServicoWsV1 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Lista todas as Ordens de Serviço")
    public PesquisarOrdensServicoRetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
