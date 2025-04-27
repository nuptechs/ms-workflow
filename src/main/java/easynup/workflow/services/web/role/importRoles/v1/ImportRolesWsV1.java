package easynup.workflow.services.web.role.importRoles.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class ImportRolesWsV1 extends BaseWs {

    @Inject
    private ImportRolesServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Import a list of roles.",
            description = """
                    The role name must unique among both imported and locally created roles.
                    Existing imported roles with the same name will be untouched.
                    If the option 'sync' is enabled, the previously imported roles that are not
                    present in the current import will be deleted.
                    A report will be returned containing the list of newly inserted roles, deleted roles
                    and the roles that already existed before the operation.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:import'"})
    public ImportRolesReturnV1 handle(@Valid @RequestBody ImportRolesParamsV1 params) {
        return serviceV1.handle(params);
    }
}
