package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarOrdensServicoWsV1 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Lista todas as Ordens de Serviço")
    @HasAuthority("atend")
    public PesquisarOrdensServicoRetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
