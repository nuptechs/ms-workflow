package easynup.workflow.services.web.status.findStatus.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class FindStatusWsV1 extends BaseWs {

    @Inject
    private FindStatusServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Fetch a status record.",
            description = """
                    Retrieve the attributes of the status.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:status'", "'workflow:status:find'"})
    public FindStatusReturnV1 handle(@Valid @RequestBody FindStatusParamsV1 params) {
        return serviceV1.handle(params);
    }
}
