package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v2;

import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;

import javax.inject.Inject;

@Ws
public class PesquisarOrdensServicoWsV2 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV2 serviceV2;

    @GetMapping
    @Operation(summary = "Lista todas as Ordens de Serviço (exemplo Java 7)")
    public PesquisarOrdensServicoRetornoV2 pesquisar2() {
        return serviceV2.pesquisar();
    }
}
