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
    @Operation(summary = "XXXXXX.",
            description = """
                    XXXXXX.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:copyWorkflow'"})
    public void handle(@Valid @RequestBody CopyWorkflowParamsV1 params) {
        serviceV1.handle(params);
    }
}
