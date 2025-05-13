package easynup.workflow.services.web.core.updateFieldPermissions.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateFieldPermissionsWsV1 extends BaseWs {

    @Inject
    private UpdateFieldPermissionsServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update field permissions customized by status for a given role and tracker.",
            description = """
                    Any customization not included in the request will be removed for the specified role and tracker.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:updateFieldPermissions'"})
    public void handle(@Valid @RequestBody UpdateFieldPermissionsParamsV1 params) {
        serviceV1.handle(params);
    }
}
