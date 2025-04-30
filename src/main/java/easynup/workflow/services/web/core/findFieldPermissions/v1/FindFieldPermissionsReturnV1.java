package easynup.workflow.services.web.core.findFieldPermissions.v1;

import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsDomainV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsMatrixRowV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldPermissionsReturnV1 {

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "UID of the role.")
    private Long roleUid;

    @Schema(description = "UID of the tracker.")
    private Long trackerUid;

    @Schema(description = "Possible fields, statuses, and permissions.")
    private FindFieldPermissionsDomainV1 domain;

    @Schema(description = "Matrix of field permission configurations for all possible statuses.")
    private List<FindFieldPermissionsMatrixRowV1> matrix;
}
