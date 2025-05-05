package easynup.workflow.services.web.core.findStatusTransitions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindStatusTransitionsStatusV1 {

    @Schema(description = "UID of the status.")
    private Long uid;

    @Schema(description = "Name of the status (unique within the same scope).")
    private String name;

    @Schema(description = "Position of the status within the same scope.")
    private Integer position;

    @Schema(description = "Indicates a final state.")
    private Boolean closed;
}
