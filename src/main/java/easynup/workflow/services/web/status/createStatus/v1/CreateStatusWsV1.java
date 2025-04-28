package easynup.workflow.services.web.status.createStatus.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.Uid;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CreateStatusWsV1 extends BaseWs {

    @Inject
    private CreateStatusServiceV1 serviceV1;

    @PostMapping
    @Operation(
        summary = "Create a new status within the given scope.",
        description = """
            The status name must be unique within its scope.
            The new status isn’t globally applicable to all trackers by default.
            Scope serves as a tenant discriminator and enables logical data isolation.
            Position is assigned automatically (starting at 1 and incremented for each new status in the same scope).
            Statuses define the possible states and govern workflow transitions for items in the specified scope.
            'closed' marks the status as a final state.
            """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:create'"})
    public Uid handle(@Valid @RequestBody CreateStatusParamsV1 params) {
        return serviceV1.handle(params);
    }
}