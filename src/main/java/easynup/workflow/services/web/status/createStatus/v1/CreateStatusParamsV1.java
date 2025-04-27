package easynup.workflow.services.web.status.createStatus.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateStatusParamsV1 {

    @Schema(description = "Scope of the new status. The scope serves as a tenant discriminator.")
    @NotBlank
    private String scope;

    @Schema(description = "Name of the new status. Must be unique within its scope.")
    @NotBlank
    private String name;

    @Schema(description = "If set, this status is a closed state.")
    private Boolean closed = false;

    @Schema(description = "If set, this status applies for all trackers.")
    private Boolean allTrackers = false;
}