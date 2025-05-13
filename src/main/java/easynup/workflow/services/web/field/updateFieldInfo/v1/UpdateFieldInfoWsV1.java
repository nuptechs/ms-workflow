package easynup.workflow.services.web.field.updateFieldInfo.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class UpdateFieldInfoWsV1 extends BaseWs {

    @Inject
    private UpdateFieldInfoServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Update the field record.",
            description = """
                    The new field name must unique within the same scope.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:update'"})
    public void handle(@Valid @RequestBody UpdateFieldInfoParamsV1 params) {
        serviceV1.handle(params);
    }
}
