package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v3;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarOrdensServicoWsV3 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV3 serviceV3;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de OS")
    @HasAuthority("atend")
    public PesquisarOrdensServicoRetornoV3 pesquisar(@Valid @ParameterObject PesquisarOrdensServicoParamsV3 params) {
        return serviceV3.pesquisar(params);
    }
}
