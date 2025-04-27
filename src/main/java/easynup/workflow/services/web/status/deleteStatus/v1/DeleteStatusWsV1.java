package easynup.workflow.services.web.status.deleteStatus.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class DeleteStatusWsV1 extends BaseWs {

    @Inject
    private DeleteStatusServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Delete a locally managed or imported role.",
            description = """
                    It is performed a soft delete. Associated status transitions, field custom visibilities and
                    field status rules will be permanently deleted.""")
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:delete'"})
    public void handle(@Valid @RequestBody DeleteStatusParamsV1 params) {
        serviceV1.handle(params);
    }
}