package easynup.workflow.services.web.role.findRoles.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.time.OffsetDateTime;

@Getter
@Builder
public class FindRolesRoleV1 {

    @Schema(description = "UID of the role, generated internally.")
    private Long uid;

    @Schema(description = "Name (unique) of the role.")
    private String name;

    @Schema(description = "Indicates whether this role is managed externally to this service.")
    private Boolean imported;

    @Schema(description = "Date of the first insertion or the last synchronization.")
    private OffsetDateTime lastImportDate;

}
