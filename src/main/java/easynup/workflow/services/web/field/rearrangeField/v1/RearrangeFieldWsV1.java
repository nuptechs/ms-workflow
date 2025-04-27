package easynup.workflow.services.web.field.rearrangeField.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class RearrangeFieldWsV1 extends BaseWs {

    @Inject
    private RearrangeFieldServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Rearrange field entry within its scope",
        description = """
                Allows reordering of existing fields within the same scope.
                """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:rearrange'"})
    public void handle(@Valid @RequestBody RearrangeFieldParamsV1 params) {
        serviceV1.handle(params);
    }
}