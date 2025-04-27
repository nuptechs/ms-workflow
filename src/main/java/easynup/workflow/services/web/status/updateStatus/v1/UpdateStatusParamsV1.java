package easynup.workflow.services.web.status.updateStatus.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStatusParamsV1 {

    @Schema(description = "UID of the status to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the status. The status name must be unique within the same scope.")
    @NotBlank
    private String name;

    @Schema(description = "Optional flag indicating whether this status is final; null means unchanged.")
    private Boolean closed;

    @Schema(description = "Optional flag indicating whether this status applies to all trackers; null means unchanged.")
    private Boolean allTrackers;
}
