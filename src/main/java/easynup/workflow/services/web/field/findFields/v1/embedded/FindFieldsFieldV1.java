package easynup.workflow.services.web.field.findFields.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindFieldsFieldV1 {

    @Schema(description = "UID of the field.")
    private Long uid;

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "Name of the field (unique within the same scope).")
    private String name;

    @Schema(description = "Position of the field within the same scope.")
    private Integer position;

    // TODO voltar modo redmine?
//    @Schema(description = "Indicates whether the field is required to be filled.")
//    private Boolean required;

    @Schema(description = "Default field permission: 'ed' (Editable), 'rq' (Required), 'ro' (Read-only).")
    private String permission;

    @Schema(description = "Indicates whether the field can be used as a filter in searches.")
    private Boolean filter;

    @Schema(description = "Indicates whether the field is searchable (can be indexed).")
    private Boolean searchable;

    @Schema(description = "Indicates whether the field is available to all roles.")
    private Boolean allRoles;

    @Schema(description = "Indicates whether the field is available to all trackers.")
    private Boolean allTrackers;

    @Schema(description = "Format specification for the field (e.g., date format, number format). " +
            "Client applications will define the meaning of this attribute.")
    private String format;

    @Schema(description = "Description of the field.")
    private String description;

    @Schema(description = "Built-in fields can not be removed via API.")
    private Boolean builtIn;
}
