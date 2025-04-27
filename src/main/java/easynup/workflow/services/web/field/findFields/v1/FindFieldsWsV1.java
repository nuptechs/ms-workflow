package easynup.workflow.services.web.field.findFields.v1;

import cloudsupport.security.HasAnyAuthority;
import cloudsupport.services.web.BaseWs;
import cloudsupport.services.web.Ws;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;

@Ws
public class FindFieldsWsV1 extends BaseWs {

    @Inject
    private FindFieldsServiceV1 serviceV1;

    @GetMapping
    @Operation(summary = "List all fields.",
            description = """            
                    Fields can be identified either by UID or by the combination of name and scope.
                    Fields can be enabled for filtering e searching (indexing), flags `filter` and `searchable`;
                    these flags are interpreted by client applications.
                    `allRoles` indicates whether the status applies to all the roles.
                    `allTrackers` indicates whether the status applies to all the trackers of the scope.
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
    @HasAnyAuthority({"'sys:admin'", "'workflow'", "'workflow:field'", "'workflow:field:find'"})
    public FindFieldsReturnV1 handle(@Valid @ParameterObject FindFieldsParamsV1 params) {
        return serviceV1.handle(params);
    }
}
