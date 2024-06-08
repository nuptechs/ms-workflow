package dominio.arquetipo.services.web.ordemServico.pesquisarOrdensServico.v2;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarOrdensServicoWsV2 extends BaseWs {

    @Inject
    private PesquisarOrdensServicoServiceV2 serviceV3;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de OS")
    @HasAuthority("atend")
    public PesquisarOrdensServicoRetornoV2 pesquisar(@Valid @ParameterObject PesquisarOrdensServicoParamsV2 params) {
        return serviceV3.pesquisar(params);
    }
}
