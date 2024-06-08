package dominio.arquetipo.services.web.executor.reativarExecutor.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class ReativarExecutorWsV1 extends BaseWs {

    @Inject
    private ReativarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Permite que novas OS possam ser encaminhadas para o Executor")
    @HasAuthority("atend:executor:manter")
    public void reativar(@Valid @RequestBody ReativarExecutorParamsV1 params) {
        serviceV1.reativar(params);
    }
}
