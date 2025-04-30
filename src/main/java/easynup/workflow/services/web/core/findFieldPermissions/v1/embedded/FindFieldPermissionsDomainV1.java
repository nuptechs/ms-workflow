package easynup.workflow.services.web.core.findFieldPermissions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldPermissionsDomainV1 {

    @Schema(description = "Possible fields (according to visibility and applicability configurations).")
    private List<FindFieldPermissionsFieldV1> fields;

    @Schema(description = "Possible statues (according to applicability configurations).")
    private List<FindFieldPermissionsStatusV1> statuses;

    @Schema(description = "Possible permissions.")
    // "ro" (read-only): The field is restricted to read-only access.
    // "rq" (required): The field value must not be null or blank.
    // "ed" (editable): The field is editable (not valid for globally required fields).
    static List<String> permissions = java.util.List.of("ro", "rq", "ed");
}
