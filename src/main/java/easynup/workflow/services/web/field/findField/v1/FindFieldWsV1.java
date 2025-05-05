package easynup.workflow.services.web.field.findField.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindFieldWsV1 extends BaseWs {

    @Inject
    private FindFieldServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "Fetch a field record.",
            description = """
                    Retrieve the attributes of the field.
                    """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:find'"})
    public FindFieldReturnV1 handle(@Valid @ParameterObject FindFieldParamsV1 params) {
        return serviceV1.handle(params);
    }
}
