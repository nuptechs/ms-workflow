package easynup.workflow.services.web.status.findStatuses.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindStatusesStatusV1 {

    @Schema(description = "UID of the status, generated internally.")
    private Long uid;

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "Name of the status (unique within the same scope).")
    private String name;

    @Schema(description = "Position of the status within the same scope.")
    private Integer position;

    @Schema(description = "Indicates a final state.")
    private Boolean closed;

    @Schema(description = "Indicates whether the status applies to all the trackers of the scope.")
    private Boolean allTrackers;
}
