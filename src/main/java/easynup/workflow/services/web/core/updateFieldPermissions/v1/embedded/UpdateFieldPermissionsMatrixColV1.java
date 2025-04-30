package easynup.workflow.services.web.core.updateFieldPermissions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateFieldPermissionsMatrixColV1 {

    @Schema(description = "UID of the status.")
    private Long statusUid;

    @Schema(description = "New permission.")
    // "ro" (read-only): The field is restricted to read-only access.
    // "rq" (required): The field value must not be null or blank.
    // "ed" (editable): The field is editable (not valid for globally required fields).
    private String permission;
}
