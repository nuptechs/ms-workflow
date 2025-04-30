package easynup.workflow.services.web.status.findStatusApplicability.v1;

import easynup.workflow.services.web.status.findStatusApplicability.v1.embedded.FindStatusApplicabilityCustomizationV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusApplicabilityReturnV1 {

    @Schema(description = "UID of the status.")
    private Long uid;

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "Name of the status (unique within the same scope).")
    private String name;

    @Schema(description = "Indicates whether the status applies to all the trackers of the scope.")
    private Boolean allTrackers;

    @Schema(description = "Trackers with a flag for each indicating whether the status applies.")
    private List<FindStatusApplicabilityCustomizationV1> customizations;
}
