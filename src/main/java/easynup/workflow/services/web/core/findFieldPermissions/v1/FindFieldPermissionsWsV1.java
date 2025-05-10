package easynup.workflow.services.web.core.findFieldPermissions.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindFieldPermissionsWsV1 extends BaseWs {

    @Inject
    private FindFieldPermissionsServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List field permission customizations by role and tracker.",
            description = """
                    Returns the array of permissions customized for all combinations of statuses and fields.
                    Attributes in the array are compacted according to the 'compactSchema' descriptor.
                    Domain data is also returned: possible statuses, possible fields, and supported
                    permissions.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:core'", "'workflow:core:findFieldPermissions'"})
    public FindFieldPermissionsReturnV1 handle(@Valid @ParameterObject FindFieldPermissionsParamsV1 params) {
        return serviceV1.handle(params);
    }
}
