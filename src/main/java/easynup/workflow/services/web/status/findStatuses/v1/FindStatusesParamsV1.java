package easynup.workflow.services.web.status.findStatuses.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FindStatusesParamsV1 {

    @Schema(description = "Scope of the trackers. The scope serves as a tenant discriminator.")
    private String scope;
}
