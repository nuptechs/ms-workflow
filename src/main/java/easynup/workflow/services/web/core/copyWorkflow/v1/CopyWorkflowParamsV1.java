package easynup.workflow.services.web.core.copyWorkflow.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CopyWorkflowParamsV1 {

    @Schema(description = "Provide either the UID or the name of the role.")
    private String fromRoleName;

    @Schema(description = "Provide either the UID or the name of the role.")
    private Long fromRoleUid;

    @Schema(description = "UID of the tracker.")
    @NotNull
    private Long fromTrackerUid;

    @Schema(description = "Provide either the UID or the name of the role.")
    private List<@NotBlank String> toRoleNames;

    @Schema(description = "Provide either the UID or the name of the role.")
    private List<@NotNull Long> toRoleUids;

    @Schema(description = "UID of the tracker.")
    @NotEmpty
    private List<@NotNull Long> toTrackerUids;
}
