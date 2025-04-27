package easynup.workflow.services.web.role.deleteRole.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteRoleParamsV1 {

    @Schema(description = "Provide either the UID or the name.")
    private String name;

    @Schema(description = "Provide either the UID or the name.")
    private Long uid;
}
