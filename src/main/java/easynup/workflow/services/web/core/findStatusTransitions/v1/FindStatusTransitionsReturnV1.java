package easynup.workflow.services.web.core.findStatusTransitions.v1;

import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsTransitionsV1;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsStatusV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusTransitionsReturnV1 {

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "UID of the role.")
    private Long roleUid;

    @Schema(description = "UID of the tracker.")
    private Long trackerUid;

    @Schema(description = "List of statues (according to applicability configurations).")
    private List<FindStatusTransitionsStatusV1> availableStatuses;

    @Schema(description = "Field permissions for each status–field combination.")
    private List<FindStatusTransitionsTransitionsV1> transitions;
}
