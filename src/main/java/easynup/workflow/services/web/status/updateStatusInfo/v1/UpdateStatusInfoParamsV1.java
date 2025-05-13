package easynup.workflow.services.web.status.updateStatusInfo.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStatusInfoParamsV1 {

    @Schema(description = "UID of the status to be updated.")
    @NotNull
    private Long uid;

    @Schema(description = "The new name of the status. The status name must be unique within the same scope.")
    private String name;

    @Schema(description = "Optional flag indicating whether this status is final; null means unchanged.")
    private Boolean closed;
}
