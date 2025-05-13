package easynup.workflow.services.web.core.describeTrackerState.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class DescribeTrackerStateWsV1 extends BaseWs {

    @Inject
    private DescribeTrackerStateServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Retrieve tracker state for the specified status and role",
            description = """
                    Retrieves the possible next statuses, available fields, and their permissions
                    for the given status and role. This endpoint enables the client application
                    to render the UI appropriately and validate workflow state transitions
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:describeTrackerState'"})
    public DescribeTrackerStateReturnV1 handle(@Valid @ParameterObject DescribeTrackerStateParamsV1 params) {
        return serviceV1.handle(params);
    }
}
