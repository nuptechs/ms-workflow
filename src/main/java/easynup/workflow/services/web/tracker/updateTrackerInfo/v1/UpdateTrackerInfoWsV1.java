package easynup.workflow.services.web.tracker.updateTrackerInfo.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateTrackerInfoWsV1 extends BaseWs {

    @Inject
    private UpdateTrackerInfoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the tracker record.",
            description = """
                    The new tracker name must unique within the same scope.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:update'"})
    public void handle(@Valid @RequestBody UpdateTrackerInfoParamsV1 params) {
        serviceV1.handle(params);
    }
}
