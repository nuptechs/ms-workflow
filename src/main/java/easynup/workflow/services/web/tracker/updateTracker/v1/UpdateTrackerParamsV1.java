package easynup.workflow.services.web.tracker.updateTracker.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTrackerParamsV1 {

    @Schema(description = "UID of the tracker to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the tracker. The tracker name must be unique within the same scope.")
    @NotBlank
    private String name;

    @Schema(description = "Default tracker status; null means unchanged.")
    private Long defaultStatusUid;
}
