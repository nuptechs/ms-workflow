package easynup.workflow.services.web.core.findStatusTransitions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusTransitionsTransitionsV1 {

    @Schema(description = "UID of the current status.")
    private Long fromStatus;

    @Schema(description = "List of UID of the next possible statuses.")
    private List<Long> nextStatusUids;
}
