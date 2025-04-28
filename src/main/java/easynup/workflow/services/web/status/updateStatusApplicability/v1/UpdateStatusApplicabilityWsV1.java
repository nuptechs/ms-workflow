package easynup.workflow.services.web.status.updateStatusApplicability.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateStatusApplicabilityWsV1 extends BaseWs {

    @Inject
    private UpdateStatusApplicabilityServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the status applicability configuration.",
            description = """
                    A status may apply globally (to all trackers) or to a custom (possibly empty) list of trackers.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:update'"})
    public void handle(@Valid @RequestBody UpdateStatusApplicabilityParamsV1 params) {
        serviceV1.handle(params);
    }
}
