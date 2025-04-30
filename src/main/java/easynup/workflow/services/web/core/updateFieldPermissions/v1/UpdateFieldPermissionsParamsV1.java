package easynup.workflow.services.web.core.updateFieldPermissions.v1;

import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsMatrixRowV1;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UpdateFieldPermissionsParamsV1 {

    @Schema(description = "Provide either the UID or the name of the role.")
    private String roleName;

    @Schema(description = "Provide either the UID or the name of the role.")
    private Long roleUid;

    @Schema(description = "UID of the tracker.")
    @NotNull
    private Long trackerUid;

    @Schema(description = "Matrix of field permission configurations for all possible statuses.")
    private List<FindFieldPermissionsMatrixRowV1> matrix;
}
