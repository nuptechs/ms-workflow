package easynup.workflow.services.web.tracker.findTracker.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class FindTrackerWsV1 extends BaseWs {

    @Inject
    private FindTrackerServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Fetch a tracker record.",
            description = """
                    Retrieve the attributes of the tracker.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:tracker'", "'workflow:tracker:find'"})
    public FindTrackerReturnV1 handle(@Valid @ParameterObject FindTrackerParamsV1 params) {
        return serviceV1.handle(params);
    }
}
