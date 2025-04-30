package easynup.workflow.services.web.core.findFieldPermissions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldPermissionsMatrixRowV1 {

    @Schema(description = "UID of the field.")
    private Long fieldUid;

    @Schema(description = "Permission by status.")
    private List<FindFieldPermissionsMatrixColV1> cols;
}
