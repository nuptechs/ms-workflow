package easynup.workflow.services.web.core.findFieldPermissions.v1;

import easynup.workflow.persistence.entities.Permission;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldPermissionV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsPermissionV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsStatusV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@Builder
public class FindFieldPermissionsReturnV1 {

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "UID of the role.")
    private Long roleUid;

    @Schema(description = "UID of the tracker.")
    private Long trackerUid;

    @Schema(description = "List of fields (according to visibility and applicability configurations).")
    private List<FindFieldPermissionsFieldV1> availableFields;

    @Schema(description = "List of statues (according to applicability configurations).")
    private List<FindFieldPermissionsStatusV1> availableStatuses;

    @Schema(description = "List of supported permissions.")
    @Builder.Default
    private List<FindFieldPermissionsPermissionV1> availablePermissions = List.of(
            new FindFieldPermissionsPermissionV1("ed", "Editable"), // Default permission (not persisted in the database)
            new FindFieldPermissionsPermissionV1(Permission.REQUIRED),
            new FindFieldPermissionsPermissionV1(Permission.READ_ONLY)
    );

    @Schema(description = "Maps abbreviated keys in the 'fieldPermissions' array to their full attribute names. This enables compact JSON.")
    @Builder.Default
    private Map<String, String> compactSchema = Map.of(
            "f", "fieldUid",
            "s", "statusUid",
            "p", "permissionId"
    );

    @Schema(description = "Field permissions for each status–field combination.")
    private List<FindFieldPermissionsFieldPermissionV1> fieldPermissions;
}
