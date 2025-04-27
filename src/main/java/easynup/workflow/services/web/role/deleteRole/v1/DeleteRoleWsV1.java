package easynup.workflow.services.web.role.deleteRole.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class DeleteRoleWsV1 extends BaseWs {

    @Inject
    private DeleteRoleServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Delete a locally managed or imported role.",
            description = """
                    Soft-delete the role, but permanently remove all associated: status transitions,
                    field visibilities, and field status rules.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:delete'"})
    public void handle(@Valid @RequestBody DeleteRoleParamsV1 params) {
        serviceV1.handle(params);
    }
}