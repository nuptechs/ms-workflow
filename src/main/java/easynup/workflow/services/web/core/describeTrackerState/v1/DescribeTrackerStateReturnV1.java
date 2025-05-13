package easynup.workflow.services.web.core.describeTrackerState.v1;

import easynup.workflow.services.web.core.describeTrackerState.v1.embedded.DescribeTrackerStateFieldPermissionV1;
import easynup.workflow.services.web.core.describeTrackerState.v1.embedded.DescribeTrackerStateFieldV1;
import easynup.workflow.services.web.core.describeTrackerState.v1.embedded.DescribeTrackerStateStatusV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldPermissionV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@Builder
public class DescribeTrackerStateReturnV1 {

    @Schema(description = "List of possible next statuses.")
    private List<DescribeTrackerStateStatusV1> nextStatuses;

    @Schema(description = "Default status when the entity is being created (currentStatusUid is null).")
    private DescribeTrackerStateStatusV1 defaultStatus;

    @Schema(description = "List of fields applicable to the given tracker and visible to the given role.")
    private List<DescribeTrackerStateFieldV1> availableFields;

    @Schema(description = "Maps abbreviated keys in the 'fieldPermissions' array to their full attribute names. This enables compact JSON.")
    @Builder.Default
    private Map<String, String> compactSchema   = Map.of(
            "f", "fieldUid",
            "s", "statusUid",
            "p", "permission"
    );

    @Schema(description = "List of field permissions customized by status.")
    private List<FindFieldPermissionsFieldPermissionV1> fieldPermissions;
}
