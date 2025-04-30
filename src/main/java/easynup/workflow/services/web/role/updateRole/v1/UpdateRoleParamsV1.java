package easynup.workflow.services.web.role.updateRole.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRoleParamsV1 {

    @Schema(description = "Provide either the UID or the name.")
    private String currentName;

    @Schema(description = "Provide either the UID or the name.")
    private Long uid;

    @Schema(description = "The new name of the role. The role name must be unique.")
    @NotBlank
    private String newName;
}
