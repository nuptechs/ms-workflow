package easynup.workflow.services.web.tracker.updateTrackerOrder.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTrackerOrderParamsV1 {

    @Schema(description = "UID of the tracker.")
    @NotNull
    private Long uid;

    @Schema(description = "New position of the tracker in the list, starting from 1, within the same scope.")
    @Min(1)
    private Integer position;

}