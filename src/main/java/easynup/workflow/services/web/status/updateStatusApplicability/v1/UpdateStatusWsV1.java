package easynup.workflow.services.web.status.updateStatusApplicability.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateStatusWsV1 extends BaseWs {

    @Inject
    private UpdateStatusServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the status record.",
            description = """
                    The new status name must unique within the same scope.
                    'closed' marks the status as a final state.
                    'allTrackers' makes the status available to all trackers.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:update'"})
    public void handle(@Valid @RequestBody UpdateStatusParamsV1 params) {
        serviceV1.handle(params);
    }
}
