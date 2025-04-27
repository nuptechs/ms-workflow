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
    @Operation(summary = "List all roles.",
            description = """
                    The role name is unique among all roles (both imported and locally created).
                    All roles have an internally generated UID.
                    If the role is imported (not managed by this service), the role name serves as a key,
                    and the internal UID may be irrelevant.""")
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:find'"})
    public FindStatusesReturnV1 handle(@Valid @ParameterObject FindStatusesParamsV1 params) {
        return serviceV1.handle(params);
    }
}
