package easynup.workflow.services.web.field.updateField.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateFieldParamsV1 {

    @Schema(description = "UID of the field to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the field. The field name must be unique within the same scope.")
    private String name;

    @Schema(description = "If set, this field is required to be filled.")
    private Boolean required;

    @Schema(description = "If set, this field can be used as a filter in searches.")
    private Boolean filter;

    @Schema(description = "If set, this field is searchable (can be indexed).")
    private Boolean searchable;

    @Schema(description = "If set, this field is available to all roles.")
    private Boolean allRoles;

    @Schema(description = "If set, this field is available to all trackers.")
    private Boolean allTrackers;

    @Schema(description = "Format specification for the field (e.g., date format, number format). " +
            "Client applications will define the meaning of this attribute.")
    private String format;

    @Schema(description = "Description of the field.")
    private String description;
}
