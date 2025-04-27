package easynup.workflow.services.web.field.createField.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFieldParamsV1 {

    @Schema(description = "Scope of the new field. The scope serves as a tenant discriminator.")
    @NotBlank
    private String scope;

    @Schema(description = "Name of the new field. Must be unique within its scope.")
    @NotBlank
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
    @NotBlank
    private String format;

    @Schema(description = "Description of the field.")
    private String description;
}