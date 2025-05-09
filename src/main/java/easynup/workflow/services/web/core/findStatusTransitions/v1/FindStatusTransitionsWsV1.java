package easynup.workflow.services.web.core.findStatusTransitions.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindStatusTransitionsWsV1 extends BaseWs {

    @Inject
    private FindStatusTransitionsServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List allowed status transitions by role and tracker.",
            description = """
                    Returns the array of allowed transition of statuses.
                    Transitions originating from null map valid statuses for new entity instances.
                    Domain data is also returned: possible statuses.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:findStatusTransitions'"})
    public FindStatusTransitionsReturnV1 handle(@Valid @ParameterObject FindStatusTransitionsParamsV1 params) {
        return serviceV1.handle(params);
    }
}
