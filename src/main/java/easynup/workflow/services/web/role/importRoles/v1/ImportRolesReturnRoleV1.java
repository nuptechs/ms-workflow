package easynup.workflow.services.web.role.importRoles.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ImportRolesReturnRoleV1 {

    @Schema(description = "Name of the imported role.")
    private String name;

    @Schema(description = "UID of the role, generated internally.")
    private Long uid;
}
