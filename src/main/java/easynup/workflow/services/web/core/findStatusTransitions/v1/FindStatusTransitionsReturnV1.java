package easynup.workflow.services.web.core.findStatusTransitions.v1;

import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsStatusV1;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsTransitionsV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusTransitionsReturnV1 {

    @Schema(description = "List of statuses applicable to the given tracker.")
    private List<FindStatusTransitionsStatusV1> availableStatuses;

    @Schema(description = "List of allowed status transitions.")
    private List<FindStatusTransitionsTransitionsV1> allowedTransitions;
}
