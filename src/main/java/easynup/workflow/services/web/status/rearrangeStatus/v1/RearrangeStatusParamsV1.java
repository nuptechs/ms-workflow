package easynup.workflow.services.web.status.rearrangeStatus.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RearrangeStatusParamsV1 {

    @Schema(description = "UID of the role to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the role. The role name must be unique.")
    @NotBlank
    private String nameAfter;

}
