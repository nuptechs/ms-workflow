package easynup.workflow.services.web.core.updateFieldPermissions.v1.embedded;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateFieldPermissionsFieldPermissionV1 {

    @Schema(description = "UID of the field.")
    @JsonAlias({"f", "fieldUid"})
    private Long fieldUid;

    @Schema(description = "UID of the status.")
    @JsonAlias({"s", "statusUid"})
    private Long statusUid;

    @Schema(description = "Permission ID: 'ed' (Editable), 'rq' (Required), 'ro' (Read-only).")
    @JsonAlias({"p", "permissionId"})
    private String permissionId;
}
