package easynup.workflow.services.web.core.findFieldPermissions.v1;

import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldPermissionV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsStatusV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@Builder
public class FindFieldPermissionsReturnV1 {

    @Schema(description = "List of statuses applicable to the given tracker.")
    private List<FindFieldPermissionsStatusV1> availableStatuses;

    @Schema(description = "List of fields applicable to the given tracker and visible to the given role.")
    private List<FindFieldPermissionsFieldV1> availableFields;

    @Schema(description = "Maps abbreviated keys in the 'fieldPermissions' array to their full attribute names. This enables compact JSON.")
    @Builder.Default
    private Map<String, String> compactSchema = Map.of(
            "f", "fieldUid",
            "s", "statusUid",
            "p", "permission"
    );

    @Schema(description = "List of field permissions customized by status.")
    private List<FindFieldPermissionsFieldPermissionV1> fieldPermissions;
}
