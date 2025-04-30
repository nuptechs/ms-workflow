package easynup.workflow.services.web.core.copyWorkflow.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class CopyWorkflowWsV1 extends BaseWs {

    @Inject
    private CopyWorkflowServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "XXXXXX.",
            description = """
                    XXXXXX.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:copyWorkflow'"})
    public void handle(@Valid @ParameterObject CopyWorkflowParamsV1 params) {
        serviceV1.handle(params);
    }
}
