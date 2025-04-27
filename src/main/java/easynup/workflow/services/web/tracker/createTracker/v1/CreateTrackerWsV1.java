package easynup.workflow.services.web.tracker.createTracker.v1;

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
public class CreateTrackerWsV1 extends BaseWs {

    @Inject
    private CreateTrackerServiceV1 serviceV1;

    @PostMapping
    @Operation(
            summary = "Create a new tracker within the given scope.",
            description = """
            The tracker name must be unique within its scope.
            Scope serves as a tenant discriminator and enables logical data isolation.
            Position is assigned automatically (starting at 1 and incremented for each new tracker in the same scope).
            Trackers represent "type" or "category" of a business entity. The tracker allows
            fine-grained control over transitions and field rules within the workflow.
            """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:create'"})
    public Uid handle(@Valid @RequestBody CreateTrackerParamsV1 params) {
        return serviceV1.handle(params);
    }
}