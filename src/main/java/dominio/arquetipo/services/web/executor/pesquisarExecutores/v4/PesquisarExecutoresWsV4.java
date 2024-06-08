package dominio.arquetipo.services.web.executor.pesquisarExecutores.v4;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class PesquisarExecutoresWsV4 extends BaseWs {

    @Inject
    private PesquisarExecutoresServiceV4 serviceV4;

    @GetMapping
    @Operation(summary = "Realiza pesquisa paginada de Executores (exemplo PageableQuery)")
    @HasAuthority("atend")
    public PesquisarExecutoresRetornoV4 pesquisar(@Valid @ParameterObject PesquisarExecutoresParamsV4 params) {
        return serviceV4.pesquisar(params);
    }
}
