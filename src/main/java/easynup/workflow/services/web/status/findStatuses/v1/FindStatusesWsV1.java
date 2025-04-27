package easynup.workflow.services.web.status.findStatuses.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindStatusesWsV1 extends BaseWs {

    @Inject
    private FindStatusesServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List all statuses.",
            description = """            
                    Status can be identified either by UID or by the combination of name and scope.
                    `Closed` statuses indicate final state.
                    Status can be applied for all the trackers of the scope (flag `allTrackers`).
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:find'"})
    public FindStatusesReturnV1 handle(@Valid @ParameterObject FindStatusesParamsV1 params) {
        return serviceV1.handle(params);
    }
}
