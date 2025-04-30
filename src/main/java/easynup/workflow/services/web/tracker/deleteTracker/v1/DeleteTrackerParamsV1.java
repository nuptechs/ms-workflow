package easynup.workflow.services.web.tracker.deleteTracker.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteTrackerParamsV1 {

    @Schema(description = "UID of the tracker.")
    @NotNull
    private Long uid;
}
