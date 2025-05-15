package easynup.workflow.services.web.status.updateStatusOrder.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateStatusOrderWsV1 extends BaseWs {

    @Inject
    private UpdateStatusOrderServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Rearrange status entry within its scope.",
        description = """
                Allows reordering of existing statuses within the same scope.
                """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:update'"})
    public void handle(@Valid @RequestBody UpdateStatusOrderParamsV1 params) {
        serviceV1.handle(params);
    }
}