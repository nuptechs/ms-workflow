package easynup.workflow.services.web.role.findRole.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FindRoleParamsV1 {

    @Schema(description = "UID of the role.")
    @NotNull
    private Long uid;
}
