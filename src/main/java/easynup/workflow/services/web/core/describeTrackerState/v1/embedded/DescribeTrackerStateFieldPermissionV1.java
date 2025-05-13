package easynup.workflow.services.web.core.describeTrackerState.v1.embedded;

import com.fasterxml.jackson.annotation.JsonAlias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class DescribeTrackerStateFieldPermissionV1 {

    @Schema(description = "UID of the status.")
    @JsonAlias("s")
    private Long statusUid;

    @Schema(description = "UID of the field.")
    @JsonAlias("f")
    private Long fieldUid;

    @Schema(description = "Permission: 'ed' (Editable), 'rq' (Required), 'ro' (Read-only).")
    @JsonAlias("p")
    private String permission;
}
