package dominio.arquetipo.services.web.executor.inativarExecutor.v1;

import cloudsupport.security.HasAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class InativarExecutorWsV1 extends BaseWs {

    @Inject
    private InativarExecutorServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Inativa um Executor para o mesmo não possa ser vinculado em novas OS",
            description = "As OSs que já estavam encaminhadas para o Executor não sofrerão impacto.")
    @HasAuthority("atend:executor:manter")
    public void inativar(@Valid @RequestBody InativarExecutorParamsV1 params) {
        serviceV1.inativar(params);
    }
}
