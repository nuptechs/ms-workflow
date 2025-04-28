package easynup.workflow.services.web.tracker.findTrackers.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindTrackersTrackerV1 {

    @Schema(description = "UID of the tracker, generated internally.")
    private Long uid;

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "Name of the tracker (unique within the same scope).")
    private String name;

    @Schema(description = "Position of the tracker within the same scope.")
    private Integer position;

    @Schema(description = "UID of the default tracker status.")
    private Long defaultStatusUid;
}
