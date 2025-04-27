package easynup.workflow.services.web.tracker.createTracker.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTrackerParamsV1 {

    @Schema(description = "Scope of the new tracker. The scope serves as a tenant discriminator.")
    @NotBlank
    private String scope;

    @Schema(description = "Name of the new tracker. Must be unique within its scope.")
    @NotBlank
    private String name;

    @Schema(description = "UID of the default tracker status.")
    @NotNull
    private Long defaultStatusUid;
}