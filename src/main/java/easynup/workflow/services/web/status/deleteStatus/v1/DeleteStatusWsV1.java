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
    @Operation(summary = "Delete a status from the specified scope.",
            description = """
                    Performs a soft delete on the status.
                    Associated workflow transitions, rules, and other dependencies will be affected.
                    Status can be identified either by UID or by the combination of name and scope.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:delete'"})
    public void handle(@Valid @RequestBody DeleteStatusParamsV1 params) {
        serviceV1.handle(params);
    }
}