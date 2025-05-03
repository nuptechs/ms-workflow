package easynup.workflow.services.web.core.findFieldPermissions.v1.embedded;

import easynup.workflow.persistence.entities.Permission;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class FindFieldPermissionsPermissionV1 {

    @Schema(description = "Permission ID.")
    private String id;

    @Schema(description = "Permission description.")
    private String description;

    public FindFieldPermissionsPermissionV1(Permission permission) {
        this.id = permission.getId() ;
        this.description = permission.getDescription();
    }
}
