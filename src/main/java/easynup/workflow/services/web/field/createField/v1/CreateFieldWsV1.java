package easynup.workflow.services.web.field.createField.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.Uid;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Ws
public class CreateFieldWsV1 extends BaseWs {

    @Inject
    private CreateFieldServiceV1 serviceV1;

    @PostMapping
    @Operation(
            summary = "Create a new custom field within the given scope.",
            description = """
            The field name must be unique within its scope.
            The new field isn’t globally applicable to all trackers by default.
            Scope serves as a tenant discriminator and enables logical data isolation.
            Fields represent data elements (attributes) that can be associated with different trackers of a business
            entity type or scope (e.g., "task", "project", "contract", "issue").
            Fields can be either build-in (part of the application's data model) or custom (user-defined).
            Only custom fields can be created and removed via webservices API.
            Fields can be enabled for filtering e searching (indexing); these flags are interpreted by client applications.
            The field format requirements is defined by the client application. Proposal:
            
            ```json
            {
                "type": "string",
                "min": 0,
                "max": 100,
                "regexp": "^[A-Za-z]+$",
                "enumeration": ["OPTION1", "OPTION2"],
                "defaultValue": "OPTION1",
                "multiple": false,
                "precision": 2,
                "scale": 0,
                "editStyle": "plain"
            }
            ```
            
            | Type                | Min / Max                    | Regexp       | Enumeration       | Multiple       | Edit Style                     |
            |---------------------|------------------------------|--------------|-------------------|----------------|--------------------------------|
            | `bool`              |                              |              |                   |                | `combo`, `checkbox`, `radio`   |
            | `string`, `text`    | Character count limits       | Validation   |                   |                | `plain`, `markdown`            |
            | `list`              |                              |              | Array of strings  | `true`/`false` | `combo`, `expanded`            |
            | `date`, `datetime`  | Unix epoch range (seconds)   |              |                   |                |                                |
            | `int`, `decimal`    | Numeric value limits         |              |                   |                |                                |
            """)
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:create'"})
    public Uid handle(@Valid @RequestBody CreateFieldParamsV1 params) {
        return serviceV1.handle(params);
    }
}