package easynup.workflow.services.web.field.findFieldVisibility.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class FindFieldVisibilityCustomizationV1 {

    @Schema(description = "UID of the role.")
    private Long roleUid;

    @Schema(description = "Name of the role (unique within the same scope).")
    private String roleName;

    @Schema(description = "Indicates whether the field is visible to the role.")
    private Boolean visible;
}
