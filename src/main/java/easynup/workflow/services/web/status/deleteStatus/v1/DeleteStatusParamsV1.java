package easynup.workflow.services.web.status.deleteStatus.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeleteStatusParamsV1 {

    @Schema(description = "UID of the status.")
    @NotNull
    private Long uid;
}