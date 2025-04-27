package easynup.workflow.services.web.tracker.findTrackers.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FindTrackersParamsV1 {

    @Schema(description = "Scope of the trackers. The scope serves as a tenant discriminator.")
    private String scope;
}
