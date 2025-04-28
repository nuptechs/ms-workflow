package easynup.workflow.services.web.field.findFieldApplicability.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class FindFieldApplicabilityWsV1 extends BaseWs {

    @Inject
    private FindFieldApplicabilityServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Get the field applicability configuration.",
            description = """
                    A field may apply globally (to all trackers) or to a custom (possibly empty) list of trackers.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:find'"})
    public FindFieldApplicabilityReturnV1 handle(@Valid @RequestBody FindFieldApplicabilityParamsV1 params) {
        return serviceV1.handle(params);
    }
}
