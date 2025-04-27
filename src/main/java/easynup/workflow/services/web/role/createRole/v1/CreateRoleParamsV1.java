package easynup.workflow.services.web.role.createRole.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRoleParamsV1 {

    @Schema(description = "Name of the new role. The role name must unique.")
    @NotBlank
    private String name;
}
