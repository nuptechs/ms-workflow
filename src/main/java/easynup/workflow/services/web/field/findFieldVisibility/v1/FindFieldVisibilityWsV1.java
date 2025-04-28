package easynup.workflow.services.web.field.findFieldVisibility.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class FindFieldVisibilityWsV1 extends BaseWs {

    @Inject
    private FindFieldVisibilityServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Get the field visibility configuration.",
            description = """
                    A field may be globally visible (to all roles) or to a custom (possibly empty) list of roles.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:find'"})
    public FindFieldVisibilityReturnV1 handle(@Valid @RequestBody FindFieldVisibilityParamsV1 params) {
        return serviceV1.handle(params);
    }
}
