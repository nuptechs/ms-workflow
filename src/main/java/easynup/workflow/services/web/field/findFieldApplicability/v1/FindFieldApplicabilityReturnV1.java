package easynup.workflow.services.web.field.findFieldApplicability.v1;

import easynup.workflow.services.web.field.findFieldApplicability.v1.embedded.FindFieldApplicabilityCustomizationV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldApplicabilityReturnV1 {

    @Schema(description = "UID of the field.")
    private Long uid;

    @Schema(description = "Scope serves as a tenant discriminator, enabling logical data isolation.")
    private String scope;

    @Schema(description = "Name of the field (unique within the same scope).")
    private String name;

    @Schema(description = "Indicates whether the field applies to all the trackers of the scope.")
    private Boolean allTrackers;

    @Schema(description = "Trackers with a flag for each indicating whether the field applies.")
    private List<FindFieldApplicabilityCustomizationV1> customizations;
}
