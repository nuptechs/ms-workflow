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

    // TODO
    @GetMapping
    @Operation(summary = "XXXXXXX.",
            description = """
                    XXXXXX
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:describeTrackerState'"})
    public DescribeTrackerStateReturnV1 handle(@Valid @ParameterObject DescribeTrackerStateParamsV1 params) {
        return serviceV1.handle(params);
    }
}
