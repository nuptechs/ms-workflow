package easynup.workflow.services.web.tracker.deleteTracker.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class DeleteTrackerWsV1 extends BaseWs {

    @Inject
    private DeleteTrackerServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Delete a tracker from the specified scope.",
            description = """
                    Soft-delete the tracker, but permanently remove all associated: status transitions,
                    status applicability entries, field applicability entries, and field status rules.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:delete'"})
    public void handle(@Valid @RequestBody DeleteTrackerParamsV1 params) {
        serviceV1.handle(params);
    }
}