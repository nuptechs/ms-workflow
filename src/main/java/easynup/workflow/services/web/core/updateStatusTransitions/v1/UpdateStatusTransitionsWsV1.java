package easynup.workflow.services.web.core.updateStatusTransitions.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateStatusTransitionsWsV1 extends BaseWs {

    @Inject
    private UpdateStatusTransitionsServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update allowed status transitions for a given role and tracker.",
            description = """
                    Any transition not included in the request will be disallowed.
                    Transitions originating from null map valid statuses for new entity instances.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:updateStatusTransitions'"})
    public void handle(@Valid @RequestBody UpdateStatusTransitionsParamsV1 params) {
        serviceV1.handle(params);
    }
}
