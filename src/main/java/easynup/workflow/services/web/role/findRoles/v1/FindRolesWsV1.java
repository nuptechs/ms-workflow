package easynup.workflow.services.web.role.findRoles.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindRolesWsV1 extends BaseWs {

    @Inject
    private FindRolesServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List all roles.",
            description = """
                    The role name is unique among all roles (both imported and locally created).
                    All roles have an internally generated UID.
                    If the role is imported (not managed by this service), the role name serves as a key,
                    and the internal UID may be irrelevant.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:find'"})
    public FindRolesReturnV1 handle(@Valid @ParameterObject FindRolesParamsV1 params) {
        return serviceV1.handle(params);
    }
}
