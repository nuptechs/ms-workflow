package easynup.workflow.services.web.core.findFieldPermissions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindFieldPermissionsFieldV1 {

    @Schema(description = "UID of the field.")
    private Long uid;

    @Schema(description = "Name of the field (unique within the same scope).")
    private String name;

    @Schema(description = "Position of the field within the same scope.")
    private Integer position;

    // TODO voltar modo redmine?
//    @Schema(description = "Indicates whether the field is required to be filled.")
//    private Boolean required;

    @Schema(description = "Default field permission: 'ed' (Editable), 'rq' (Required), 'ro' (Read-only).")
    private String permission;
}
