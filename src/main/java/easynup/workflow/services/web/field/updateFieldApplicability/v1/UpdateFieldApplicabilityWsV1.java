package easynup.workflow.services.web.field.updateFieldApplicability.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateFieldApplicabilityWsV1 extends BaseWs {

    @Inject
    private UpdateFieldApplicabilityServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the field applicability configuration.",
            description = """
                    A field may apply globally (to all trackers) or to a custom (possibly empty) list of trackers.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:update'"})
    public void handle(@Valid @RequestBody UpdateFieldApplicabilityParamsV1 params) {
        serviceV1.handle(params);
    }
}
