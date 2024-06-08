package dominio.arquetipo.services.web.executor.pesquisarExecutores.v3;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarExecutoresWsV3 extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV3 serviceV3;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de Executores (exemplo Criteria)")
    @HasAuthority("atend")
    public PesquisarExecutoresRetornoV3 pesquisar(@Valid @ParameterObject PesquisarExecutoresParamsV3 params) {
        return serviceV3.pesquisar(params);
    }
}
