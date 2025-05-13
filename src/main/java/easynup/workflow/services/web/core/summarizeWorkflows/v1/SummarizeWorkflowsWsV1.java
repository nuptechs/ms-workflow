package easynup.workflow.services.web.core.summarizeWorkflows.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import easynup.workflow.services.web.core.describeTrackerState.v1.DescribeTrackerStateParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class SummarizeWorkflowsWsV1 extends BaseWs {

    @Inject
    private SummarizeWorkflowsServiceV1 serviceV1;

    // TODO
    @GetMapping
    @Operation(summary = "XXXXXXX.",
            description = """
                    XXXXXX
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:summarizeWorkflows'"})
    public SummarizeWorkflowsReturnV1 handle(@Valid @ParameterObject DescribeTrackerStateParamsV1 params) {
        return serviceV1.handle(params);
    }
}
