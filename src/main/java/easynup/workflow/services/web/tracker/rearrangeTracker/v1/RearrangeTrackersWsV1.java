package easynup.workflow.services.web.tracker.rearrangeTracker.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class RearrangeTrackersWsV1 extends BaseWs {

    @Inject
    private RearrangeTrackersServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Rearrange tracker entry within its scope",
        description = """
                Allows reordering of existing trackers within the same scope.
                """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:rearrange'"})
    public void handle(@Valid @RequestBody RearrangeTrackersParamsV1 params) {
        serviceV1.handle(params);
    }
}