package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v2;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarOrdensServicoWsV2 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV2 serviceV2;

    @GetMapping
    @Operation(summary = "Lista todas as Ordens de Serviço (exemplo Java 7)")
    @HasAuthority("atend")
    public PesquisarOrdensServicoRetornoV2 pesquisar() {
        return serviceV2.pesquisar();
    }
}
