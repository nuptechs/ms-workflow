package easynup.workflow.services.web.field.deleteField.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class DeleteFieldWsV1 extends BaseWs {

    @Inject
    private DeleteFieldServiceV1 serviceV1;

    @PostMapping
    @Operation(summary = "Delete a custom field from the specified scope.",
            description = """
                    Soft-delete the field, but permanently remove all associated: field visibilities entries, 
                    field applicability entries, and field status rules.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:delete'"})
    public void handle(@Valid @RequestBody DeleteFieldParamsV1 params) {
        serviceV1.handle(params);
    }
}