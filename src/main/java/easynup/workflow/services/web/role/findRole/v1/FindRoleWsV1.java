package easynup.workflow.services.web.role.findRole.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindRoleWsV1 extends BaseWs {

    @Inject
    private FindRoleServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Fetch a role record.",
            description = """
                    Retrieve the attributes of the role.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:find'"})
    public FindRoleReturnV1 handle(@Valid @ParameterObject FindRoleParamsV1 params) {
        return serviceV1.handle(params);
    }
}
