package easynup.workflow.services.web.status.findStatusApplicability.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindStatusApplicabilityCustomizationV1 {

    @Schema(description = "UID of the tracker.")
    private Long trackerUid;

    @Schema(description = "Name of the tracker (unique within the same scope).")
    private String trackerName;

    @Schema(description = "Indicates whether the status applies to the tracker.")
    private Boolean applicable;
}
