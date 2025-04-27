package easynup.workflow.services.web.status.rearrangeStatus.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class RearrangeStatusWsV1 extends BaseWs {

    @Inject
    private RearrangeStatusServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the name of a locally managed role.",
            description = """
                    The new role name must unique among both imported and locally created roles.
                    Imported roles can not be changed.""")
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:role'", "'workflow:role:update'"})
    public void handle(@Valid @RequestBody RearrangeStatusParamsV1 params) {
        serviceV1.handle(params);
    }
}
