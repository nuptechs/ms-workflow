package easynup.workflow.services.web.role.createRole.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.Uid;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CreateRoleWsV1 extends BaseWs {

    @Inject
    private CreateRoleServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Create a locally managed role.",
            description = """
                    The role name must unique among both imported and locally created roles.
                    Role represents an access level assigned to a user or group of users.
                    It allows fine-grained control over transitions and field rules within the workflow.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:create'"})
    public Uid handle(@Valid @RequestBody CreateRoleParamsV1 params) {
        return serviceV1.handle(params);
    }
}
