package easynup.workflow.services.web.tracker.updateTrackerInfo.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTrackerInfoParamsV1 {

    @Schema(description = "UID of the tracker to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the tracker. The tracker name must be unique within the same scope.")
    private String name;

    @Schema(description = "Default tracker status; null means unchanged.")
    private Long defaultStatusUid;
}
