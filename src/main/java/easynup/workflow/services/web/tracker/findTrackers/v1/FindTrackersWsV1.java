package easynup.workflow.services.web.tracker.findTrackers.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindTrackersWsV1 extends BaseWs {

    @Inject
    private FindTrackersServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List all trackers.",
            description = """            
                    Trackers can be identified either by UID or by the combination of name and scope.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:find'"})
    public FindTrackersReturnV1 handle(@Valid @ParameterObject FindTrackersParamsV1 params) {
        return serviceV1.handle(params);
    }
}
