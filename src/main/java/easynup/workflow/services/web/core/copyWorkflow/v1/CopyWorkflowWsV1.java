package easynup.workflow.services.web.core.copyWorkflow.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CopyWorkflowWsV1 extends BaseWs {

    @Inject
    private CopyWorkflowServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Copy the workflow (transitions and field permissions) from a given role-tracker pair to another role and tracker.",
            description = """
                    Copy custom field visibility configuration to the destination roles.
                    Copy custom field applicability configuration to the destination trackers.
                    Copy custom status applicability configuration to the destination trackers.
                    Copy status transitions to the destination roles and trackers.
                    Copy field permission customizations to the destination roles and trackers.
                    Before copying the workflow, this operation will remove all existing configurations associated with the
                    destination role and tracker.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:copyWorkflow'"})
    public void handle(@Valid @RequestBody CopyWorkflowParamsV1 params) {
        serviceV1.handle(params);
    }
}
