package easynup.workflow.services.web.core.findFieldPermissions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindFieldPermissionsMatrixColV1 {

    @Schema(description = "UID of the status.")
    private Long statusUid;

    @Schema(description = "Current permission.")
    private String permission;
}
