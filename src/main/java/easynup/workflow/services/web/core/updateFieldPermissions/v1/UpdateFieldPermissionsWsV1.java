package easynup.workflow.services.web.core.updateFieldPermissions.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class UpdateFieldPermissionsWsV1 extends BaseWs {

    @Inject
    private UpdateFieldPermissionsServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "XXXXXXXX.",
            description = """
                    XXXXXXX.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:updateFieldPermissions'"})
    public void handle(@Valid @ParameterObject UpdateFieldPermissionsParamsV1 params) {
        serviceV1.handle(params);
    }
}
