package easynup.workflow.services.web.role.importRoles.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ImportRolesReturnV1 {

    @Schema(description = "List of newly inserted roles.")
    private List<ImportRolesReturnRoleV1> inserted;

    @Schema(description = "List of roles that already existed before the operation.")
    private List<ImportRolesReturnRoleV1> alreadyExisted;

    @Schema(description = "List of soft-deleted roles (if synch option enabled).")
    private List<ImportRolesReturnRoleV1> deleted;
}
