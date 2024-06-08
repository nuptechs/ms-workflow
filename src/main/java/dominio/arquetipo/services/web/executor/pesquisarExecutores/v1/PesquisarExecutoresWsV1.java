package dominio.arquetipo.services.web.executor.pesquisarExecutores.v1;

import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarExecutoresWsV1 extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Lista todos os Executores")
    public PesquisarExecutoresRetornoV1 pesquisar() {
        return serviceV1.pesquisar();
    }
}
